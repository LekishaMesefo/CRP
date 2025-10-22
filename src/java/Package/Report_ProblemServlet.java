package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDateTime;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ReportProblem")
public class Report_ProblemServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Collect data from form
        String problemDescription = request.getParameter("problem_description");
        String venue = request.getParameter("venue");
        String reporterName = request.getParameter("reporter_name");
        String reporterEmail = request.getParameter("reporter_email");
        String reportedTo = request.getParameter("reported_to");  // Optional, depending on your form
        String status = "Not started"; // Default status when problem is first reported
        LocalDateTime createdAt = LocalDateTime.now();

        int generatedId = -1; // Will hold the auto-generated problem ID

        try (Connection conn = DBConnection.getConnection()) {

            // Insert new problem and auto-generate ID
            String insertProblemSQL = "INSERT INTO public.\"Problems\" " +
                    "(problem_description, venue, reporter_name, reporter_email, created_at) " +
                    "VALUES (?, ?, ?, ?, ?) RETURNING id";

            PreparedStatement ps1 = conn.prepareStatement(insertProblemSQL);
            ps1.setString(1, problemDescription);
            ps1.setString(2, venue);
            ps1.setString(3, reporterName);
            ps1.setString(4, reporterEmail);
            ps1.setObject(5, createdAt);

            ResultSet rs = ps1.executeQuery();
            if (rs.next()) {
                generatedId = rs.getInt("id");
            }
            rs.close();
            ps1.close();

            // Insert into Check table using generated ID
            String insertCheckSQL = "INSERT INTO public.\"Check\" (id, reported_to, \"Status\") VALUES (?, ?, ?)";
            PreparedStatement ps2 = conn.prepareStatement(insertCheckSQL);
            ps2.setInt(1, generatedId);
            ps2.setString(2, reportedTo != null ? reportedTo : "N/A");
            ps2.setString(3, status);
            ps2.executeUpdate();
            ps2.close();

            // Forward the generated ID to the JSP for display
            request.setAttribute("generatedId", generatedId);
            request.getRequestDispatcher("Report_Problem.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.setContentType("text/html");
            response.getWriter().println("<p style='color:red;'>Error saving problem report: " + e.getMessage() + "</p>");
        }
    }
}
