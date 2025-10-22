package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/CheckProblem")
public class Check_ProblemServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        String reporterName = request.getParameter("reporter_name");

        try (Connection conn = DBConnection.getConnection()) {

            // ✅ Added reported_to and Steps fields
            String sql = "SELECT c.\"Status\", c.\"reported_to\", c.\"Steps\", " +
                         "p.problem_description, p.venue, p.created_at " +
                         "FROM public.\"Check\" c " +
                         "JOIN public.\"Problems\" p ON c.id = p.id " +
                         "WHERE c.id = ? AND p.reporter_name = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(idParam));
            ps.setString(2, reporterName);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Send data to JSP
                request.setAttribute("status", rs.getString("Status"));
                request.setAttribute("reported_to", rs.getString("reported_to"));
                request.setAttribute("Steps", rs.getString("Steps"));
                request.setAttribute("description", rs.getString("problem_description"));
                request.setAttribute("venue", rs.getString("venue"));
                request.setAttribute("created_at", rs.getTimestamp("created_at"));

                request.getRequestDispatcher("Check_Problem.jsp").forward(request, response);

            } else {
                request.setAttribute("error", "No record found for the provided ID and name.");
                request.getRequestDispatcher("Check_Problem.jsp").forward(request, response);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
