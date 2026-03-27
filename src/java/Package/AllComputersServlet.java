package Package;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AllComputers")
public class AllComputersServlet extends HttpServlet {

    static {
        try { Class.forName("org.postgresql.Driver"); }
        catch (Exception e) { e.printStackTrace(); }
    }

    private static final String URL =
        "jdbc:postgresql://168.172.97.4:5432/TUT_ProblemReports?sslmode=disable";

    private static final String USER = "postgres";
    private static final String PASSWORD = "Lekisha18";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String searchDept = request.getParameter("searchDepartment");
        String message = request.getParameter("message");
        List<ComputerInventory> list = new ArrayList<>();

        String sql = "SELECT * FROM \"Computers\"";
        if (searchDept != null && !searchDept.isEmpty())
            sql += " WHERE \"Department\" ILIKE ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (searchDept != null && !searchDept.isEmpty())
                stmt.setString(1, "%" + searchDept + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ComputerInventory c = new ComputerInventory();
                c.setId(rs.getInt("id"));
                c.setLabName(rs.getString("LabName"));
                c.setDepartment(rs.getString("Department"));
                c.setHOD(rs.getString("HOD"));
                c.setPC_Number(rs.getString("PC_Number"));
                c.setLab_Capacity(rs.getInt("Lab_Capacity"));
                c.setSerial_Number(rs.getString("Serial_Number"));
                c.setPC_Brand(rs.getString("PC_Brand"));
                c.setProcessor_Type(rs.getString("Processor_Type"));
                c.setMemory_Installed(rs.getString("Memory_Installed"));
                c.setProcurement_Date(rs.getDate("Procurement_Date"));
                c.setHard_drive_typeANDsize(rs.getString("Hard_drive_typeANDsize"));
                c.setPurchase_Order_Number(rs.getString("Purchase_Order_Number"));
                c.setOperating_System(rs.getString("Operating_System"));
                c.setOffice_Installed(rs.getString("Office_Installed"));
                list.add(c);
            }

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        }

        request.setAttribute("computersList", list);
        request.setAttribute("message", message);
        request.getRequestDispatcher("AllComputers.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        String msg = "";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            switch (action) {
                case "Add": add(request, conn); msg="Computer Added Successfully!"; break;
                case "Save": update(request, conn); msg="Computer Updated Successfully!"; break;
                case "Delete": delete(request, conn); msg="Computer Deleted Successfully!"; break;
            }
        } catch (Exception e) {
            msg = "ERROR: " + e.getMessage();
        }

        response.sendRedirect(request.getContextPath() + "/AllComputers?message=" + msg);
    }

    private void add(HttpServletRequest request, Connection conn) throws Exception {
        String sql = """
            INSERT INTO "Computers"
            ("LabName","Department","HOD","PC_Number","Lab_Capacity","Serial_Number",
            "PC_Brand","Processor_Type","Memory_Installed","Procurement_Date",
            "Hard_drive_typeANDsize","Purchase_Order_Number","Operating_System","Office_Installed")
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParams(request, stmt);
            stmt.executeUpdate();
        }
    }

    private void update(HttpServletRequest request, Connection conn) throws Exception {
        int id = Integer.parseInt(request.getParameter("Id"));
        String sql = """
            UPDATE "Computers" SET
            "LabName"=?, "Department"=?, "HOD"=?, "PC_Number"=?, "Lab_Capacity"=?, "Serial_Number"=?,
            "PC_Brand"=?, "Processor_Type"=?, "Memory_Installed"=?, "Procurement_Date"=?,
            "Hard_drive_typeANDsize"=?, "Purchase_Order_Number"=?, "Operating_System"=?, "Office_Installed"=?
            WHERE id=?
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParams(request, stmt);
            stmt.setInt(15, id);
            stmt.executeUpdate();
        }
    }

    private void delete(HttpServletRequest request, Connection conn) throws Exception {
        int id = Integer.parseInt(request.getParameter("Id"));
        String sql = "DELETE FROM \"Computers\" WHERE id=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    private void setParams(HttpServletRequest request, PreparedStatement stmt) throws Exception {
        stmt.setString(1, request.getParameter("LabName"));
        stmt.setString(2, request.getParameter("Department"));
        stmt.setString(3, request.getParameter("HOD"));
        stmt.setString(4, request.getParameter("PC_Number"));
        stmt.setInt(5, safeInt(request.getParameter("Lab_Capacity")));
        stmt.setString(6, request.getParameter("Serial_Number"));
        stmt.setString(7, request.getParameter("PC_Brand"));
        stmt.setString(8, request.getParameter("Processor_Type"));
        stmt.setString(9, request.getParameter("Memory_Installed"));
        stmt.setDate(10, safeDate(request.getParameter("Procurement_Date")));
        stmt.setString(11, request.getParameter("Hard_drive_typeANDsize"));
        stmt.setString(12, request.getParameter("Purchase_Order_Number"));
        stmt.setString(13, request.getParameter("Operating_System"));
        stmt.setString(14, request.getParameter("Office_Installed"));
    }

    private int safeInt(String v) {
        try { return Integer.parseInt(v); } catch (Exception e) { return 0; }
    }

    private java.sql.Date safeDate(String v) {
        try { return java.sql.Date.valueOf(v); } catch (Exception e) { return null; }
    }
}