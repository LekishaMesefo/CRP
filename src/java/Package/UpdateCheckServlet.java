package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/UpdateCheck")
public class UpdateCheckServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Boolean isAdmin = (Boolean) request.getSession().getAttribute("isAdmin");
        if (isAdmin == null || !isAdmin) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied: Admins only.");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String reportedTo = request.getParameter("reported_to");
        String status = request.getParameter("status");
        String steps = request.getParameter("steps");

        String sql = "UPDATE public.\"Check\" SET reported_to = ?, \"Status\" = ?, \"Steps\" = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, reportedTo);
            stmt.setString(2, status);
            stmt.setString(3, steps);
            stmt.setInt(4, id);
            stmt.executeUpdate();

            response.sendRedirect("AllSolvedProblems");

        } catch (SQLException e) {
            throw new ServletException("Error updating record", e);
        }
    }
}
