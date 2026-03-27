package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.mail.*;
import javax.mail.internet.*;

@WebServlet("/AllSolvedProblems")
public class All_SolvedServlet extends HttpServlet {

    private static final String ADMIN_PASSWORD = "Lekisha18";
    private static final String SENDER_EMAIL = "lekisha.kennkay@gmail.com";
    private static final String SENDER_PASSWORD = "fawk sjsv bbre mjvm";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<ProblemRecord> problems = new ArrayList<>();
        String searchReportedTo = request.getParameter("searchReportedTo");

        String sql =
                "SELECT p.id, p.\"problem_description\", p.venue, p.reporter_name, p.reporter_email, p.created_at, " +
                "c.reported_to, c.\"Status\", c.\"Steps\" " +
                "FROM public.\"Problems\" p " +
                "LEFT JOIN public.\"Check\" c ON p.id = c.id ";

        if (searchReportedTo != null && !searchReportedTo.trim().isEmpty()) {
            sql += "WHERE LOWER(c.reported_to) LIKE ? ";
        }

        sql += "ORDER BY p.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (searchReportedTo != null && !searchReportedTo.trim().isEmpty()) {
                stmt.setString(1, "%" + searchReportedTo.trim().toLowerCase() + "%");
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ProblemRecord record = new ProblemRecord();
                    record.setId(rs.getInt("id"));
                    record.setProblemDescription(rs.getString("problem_description"));
                    record.setVenue(rs.getString("venue"));
                    record.setReporterName(rs.getString("reporter_name"));
                    record.setReporterEmail(rs.getString("reporter_email"));
                    record.setCreatedAt(
                            rs.getTimestamp("created_at") != null ?
                                    rs.getTimestamp("created_at").toString() : ""
                    );
                    record.setReportedTo(rs.getString("reported_to"));
                    record.setStatus(rs.getString("Status"));
                    record.setSteps(rs.getString("Steps"));
                    problems.add(record);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Error fetching reported problems: " + e.getMessage(), e);
        }

        request.setAttribute("searchReportedTo", searchReportedTo);
        request.setAttribute("problems", problems);
        request.getRequestDispatcher("/AllSolvedProblems.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String password = request.getParameter("admin_password");

        if (password == null || !password.equals(ADMIN_PASSWORD)) {
            request.setAttribute("error", "Access denied: Incorrect admin password.");
            processRequest(request, response);
            return;
        }

        String action = request.getParameter("action");

        try (Connection conn = DBConnection.getConnection()) {

            if ("deleteAll".equals(action)) {

                try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM public.\"Check\"")) {
                    stmt.executeUpdate();
                }
                try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM public.\"Problems\"")) {
                    stmt.executeUpdate();
                }

                request.setAttribute("message", "ALL reported problems have been deleted successfully.");

            } else if ("deleteByDate".equals(action)) {

                String dateStr = request.getParameter("delete_date");

                if (dateStr != null && !dateStr.isEmpty()) {
                    java.sql.Date selectedDate = java.sql.Date.valueOf(dateStr);

                    try (PreparedStatement stmt = conn.prepareStatement(
                            "DELETE FROM public.\"Check\" WHERE id IN " +
                                    "(SELECT id FROM public.\"Problems\" WHERE created_at < ?)")) {
                        stmt.setDate(1, selectedDate);
                        stmt.executeUpdate();
                    }

                    try (PreparedStatement stmt = conn.prepareStatement(
                            "DELETE FROM public.\"Problems\" WHERE created_at < ?")) {
                        stmt.setDate(1, selectedDate);
                        stmt.executeUpdate();
                    }

                    request.setAttribute("message", "All reports older than " + dateStr + " have been deleted.");
                }

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                String reportedTo = request.getParameter("reported_to");
                String steps = request.getParameter("steps");
                String status = (steps != null && !steps.trim().isEmpty()) ? "Done" : "Taken";
                String updateSql = "UPDATE public.\"Check\" SET reported_to=?, \"Status\"=?, \"Steps\"=? WHERE id=?";
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setString(1, reportedTo);
                    ps.setString(2, status);
                    ps.setString(3, steps);
                    ps.setInt(4, id);
                    int updated = ps.executeUpdate();

                    if (updated == 0) {
                        String insertSql = "INSERT INTO public.\"Check\" (id, reported_to, \"Status\", \"Steps\") VALUES (?, ?, ?, ?)";
                        try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                            insertPs.setInt(1, id);
                            insertPs.setString(2, reportedTo);
                            insertPs.setString(3, status);
                            insertPs.setString(4, steps);
                            insertPs.executeUpdate();
                        }
                    }
                }

                if ("Done".equals(status)) {
                    String reporterEmail = "";
                    try (PreparedStatement ps = conn.prepareStatement(
                            "SELECT reporter_email FROM public.\"Problems\" WHERE id=?")) {
                        ps.setInt(1, id);
                        try (ResultSet rs = ps.executeQuery()) {
                            if (rs.next()) {
                                reporterEmail = rs.getString("reporter_email");
                            }
                        }
                    }

                    if (reporterEmail != null && reporterEmail.toLowerCase().endsWith("@tut.ac.za")) {
                        sendEmailToReporter(reporterEmail, id);
                    }
                }

                request.setAttribute("message", "Problem updated successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error processing request: " + e.getMessage());
        }

        processRequest(request, response);
    }

    private void sendEmailToReporter(String reporterEmail, int id) {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
            }
        });

        try {
            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(SENDER_EMAIL));
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(reporterEmail));
            msg.setSubject("Your reported problem has been fixed");

            String htmlBody = "<h3>Hello,</h3>"
                            + "<p>Your reported problem (ID: " + id + ") has been resolved.</p>"
                            + "<p>Thank you for reporting it.</p>";

            msg.setContent(htmlBody, "text/html; charset=UTF-8");

            Transport.send(msg);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
