package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// This servlet displays and updates all problems
@WebServlet("/AllSolvedProblems")
public class All_SolvedServlet extends HttpServlet {

    // ✅ Admin password
    private static final String ADMIN_PASSWORD = "LekishaKenneline";

    // -------------------- FETCH DATA (with optional search) --------------------
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<ProblemRecord> problems = new ArrayList<>();

        // ✅ Check if user searched for "reported_to"
        String searchReportedTo = request.getParameter("searchReportedTo");

        // ✅ SQL query — includes search if provided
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
                            rs.getTimestamp("created_at") != null
                                    ? rs.getTimestamp("created_at").toString()
                                    : ""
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

        // ✅ Keep search term visible in JSP
        request.setAttribute("searchReportedTo", searchReportedTo);
        request.setAttribute("problems", problems);
        request.getRequestDispatcher("/AllSolvedProblems.jsp").forward(request, response);
    }

    // -------------------- DISPLAY DATA --------------------
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    // -------------------- HANDLE UPDATES --------------------
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String password = request.getParameter("admin_password");

        // Require correct admin password to update
        if (password == null || !password.equals(ADMIN_PASSWORD)) {
            request.setAttribute("error", "Access denied: Incorrect password.");
            processRequest(request, response);
            return;
        }

        // Get fields from the form
        int id = Integer.parseInt(request.getParameter("id"));
        String reportedTo = request.getParameter("reported_to");
        String status = request.getParameter("status");
        String steps = request.getParameter("steps");

        // Check if record already exists in "Check"
        String checkSql = "SELECT id FROM public.\"Check\" WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                // Update existing record
                String updateSql = "UPDATE public.\"Check\" " +
                                   "SET reported_to = ?, \"Status\" = ?, \"Steps\" = ? WHERE id = ?";
                try (PreparedStatement stmt = conn.prepareStatement(updateSql)) {
                    stmt.setString(1, reportedTo);
                    stmt.setString(2, status);
                    stmt.setString(3, steps);
                    stmt.setInt(4, id);
                    stmt.executeUpdate();
                }
            } else {
                // Insert new record if it doesn't exist
                String insertSql = "INSERT INTO public.\"Check\" (id, reported_to, \"Status\", \"Steps\") VALUES (?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                    stmt.setInt(1, id);
                    stmt.setString(2, reportedTo);
                    stmt.setString(3, status);
                    stmt.setString(4, steps);
                    stmt.executeUpdate();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error updating record: " + e.getMessage());
        }

        // Refresh problem list after update
        processRequest(request, response);
    }
}
