package Package;

import db.DBConnection;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/TakeOverTask")
public class TakeOverTask extends HttpServlet {

    private static final String STATUS_TAKEN = "Taken";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam != null) {
            try (Connection conn = DBConnection.getConnection()) {

                int taskId = Integer.parseInt(idParam);

                String sql = "SELECT reported_to, \"Status\" FROM public.\"Check\" WHERE id=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, taskId);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    request.setAttribute("currentTechnician", rs.getString("reported_to"));
                    request.setAttribute("currentStatus", rs.getString("Status"));
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        request.getRequestDispatcher("TakeOverTask.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String technicianName = request.getParameter("reported_to");
        String idParam = request.getParameter("id");

        if (idParam == null) {
            request.setAttribute("errorMessage", "Invalid Task ID.");
            request.getRequestDispatcher("TakeOverTask.jsp").forward(request, response);
            return;
        }

        if (technicianName == null || technicianName.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Technician name is required.");
            request.getRequestDispatcher("TakeOverTask.jsp").forward(request, response);
            return;
        }

        int taskId = Integer.parseInt(idParam);

        try (Connection conn = DBConnection.getConnection()) {

            String selectSQL = "SELECT reported_to, \"Status\" FROM public.\"Check\" WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(selectSQL);
            ps.setInt(1, taskId);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                request.setAttribute("errorMessage", "Task not found.");
                request.getRequestDispatcher("TakeOverTask.jsp").forward(request, response);
                return;
            }

            String currentTechnician = rs.getString("reported_to");
            String currentStatus = rs.getString("Status");

            // ❌ Already taken
            if (STATUS_TAKEN.equalsIgnoreCase(currentStatus)) {
                request.setAttribute("errorMessage",
                        "Task already taken by " + currentTechnician);
            } else {
                String updateSQL = "UPDATE public.\"Check\" SET reported_to=?, \"Status\"=? "
                        + "WHERE id=? AND (\"Status\" IS NULL OR \"Status\" <> ?)";

                PreparedStatement updatePs = conn.prepareStatement(updateSQL);
                updatePs.setString(1, technicianName);
                updatePs.setString(2, STATUS_TAKEN);
                updatePs.setInt(3, taskId);
                updatePs.setString(4, STATUS_TAKEN);

                int rowsUpdated = updatePs.executeUpdate();

                if (rowsUpdated == 0) {
                    request.setAttribute("errorMessage",
                            "Task already taken by " + currentTechnician);
                } else {
                    request.setAttribute("successMessage",
                            "Task ID " + taskId + " successfully taken over!");
                }
            }

            String refreshSQL = "SELECT reported_to, \"Status\" FROM public.\"Check\" WHERE id=?";
            PreparedStatement refreshPs = conn.prepareStatement(refreshSQL);
            refreshPs.setInt(1, taskId);
            ResultSet refreshRs = refreshPs.executeQuery();

            if (refreshRs.next()) {
                request.setAttribute("currentTechnician", refreshRs.getString("reported_to"));
                request.setAttribute("currentStatus", refreshRs.getString("Status"));
            }

            request.setAttribute("id", taskId);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
        }

        request.getRequestDispatcher("TakeOverTask.jsp").forward(request, response);
    }
}