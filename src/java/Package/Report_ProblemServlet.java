package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDateTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

@WebServlet("/ReportProblem")
public class Report_ProblemServlet extends HttpServlet {

    private static final String SENDER_EMAIL = "lekisha.kennkay@gmail.com";
    private static final String SENDER_PASSWORD = "fawk sjsv bbre mjvm";

    private static final String[] TECH_EMAILS = {
        "lekisha.kennkay@gmail.com",
        "mesefolekisha@gmail.com"
    };

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String problemDescription = request.getParameter("problem_description");
        String venue = request.getParameter("venue");
        String reporterName = request.getParameter("reporter_name");
        String reporterEmail = request.getParameter("reporter_email");
        String reportedTo = request.getParameter("reported_to");
        String status = "Not started";
        LocalDateTime createdAt = LocalDateTime.now();

        if (reporterEmail == null || !reporterEmail.toLowerCase().endsWith("@tut.ac.za")) {
            request.setAttribute("error", "Reporter email must end with @tut.ac.za");
            request.getRequestDispatcher("Report_Problem.jsp").forward(request, response);
            return;
        }

        int generatedId = -1;

        try (Connection conn = DBConnection.getConnection()) {

            String insertProblemSQL = "INSERT INTO public.\"Problems\" "
                    + "(problem_description, venue, reporter_name, reporter_email, created_at) "
                    + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps1 = conn.prepareStatement(insertProblemSQL, Statement.RETURN_GENERATED_KEYS)) {
                ps1.setString(1, problemDescription);
                ps1.setString(2, venue);
                ps1.setString(3, reporterName);
                ps1.setString(4, reporterEmail);
                ps1.setObject(5, createdAt);
                ps1.executeUpdate();

                try (ResultSet rs = ps1.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }

            String insertCheckSQL = "INSERT INTO public.\"Check\" (id, reported_to, \"Status\") VALUES (?, ?, ?)";
            try (PreparedStatement ps2 = conn.prepareStatement(insertCheckSQL)) {
                ps2.setInt(1, generatedId);
                ps2.setString(2, reportedTo != null ? reportedTo : "N/A");
                ps2.setString(3, status);
                ps2.executeUpdate();
            }

            request.setAttribute("generatedId", generatedId);
            request.setAttribute("message", "Problem reported successfully!");

            try {
                sendEmailToTechnicians(generatedId, problemDescription, venue, reporterName, reporterEmail);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Problem saved, but email to technician failed: " + e.getMessage());
            }

            request.getRequestDispatcher("Report_Problem.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error saving problem: " + e.getMessage());
            request.getRequestDispatcher("Report_Problem.jsp").forward(request, response);
        }
    }

    private void sendEmailToTechnicians(int id, String description, String venue,
                                        String reporterName, String reporterEmail) throws MessagingException {

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, SENDER_PASSWORD);
            }
        });

        MimeMessage msg = new MimeMessage(session);
        msg.setFrom(new InternetAddress(SENDER_EMAIL));

        for (String techEmail : TECH_EMAILS) {
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(techEmail));
        }

        msg.setSubject("New Problem Reported (ID: " + id + ")");

        
        String takeOverLink = "http://168.172.97.4:8085/CRP/TakeOverTask?id=" + id;

        String htmlBody = ""
            + "<h2>New Computer Problem Reported</h2>"
            + "<p><b>Problem ID:</b> " + id + "</p>"
            + "<p><b>Description:</b> " + description + "</p>"
            + "<p><b>Venue:</b> " + venue + "</p>"
            + "<p><b>Reported By:</b> " + reporterName + "</p>"
            + "<p><b>Reporter Email:</b> " + reporterEmail + "</p>"
            + "<p><b>Status:</b> Not started</p>"
            + "<p><b>Reported At:</b> " + LocalDateTime.now() + "</p><br>"
            + "<a href='" + takeOverLink + "' "
            + "style='padding:12px 20px; background:#004B87; color:white; "
            + "text-decoration:none; border-radius:6px; font-size:16px;'>"
            + "Take Over This Task</a>";

        msg.setContent(htmlBody, "text/html; charset=UTF-8");

        Transport.send(msg);
    }
}