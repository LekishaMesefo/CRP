package Package;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminLogin")
public class AdminLoginServlet extends HttpServlet {

    private static final String ADMIN_PASSWORD = "LekishaKenneline"; // Change this to your chosen password!

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String enteredPassword = request.getParameter("password");

        if (ADMIN_PASSWORD.equals(enteredPassword)) {
            request.getSession().setAttribute("isAdmin", true);
            response.sendRedirect("AllSolvedProblems");
        } else {
            request.setAttribute("error", "Invalid password. Try again.");
            request.getRequestDispatcher("adminLogin.jsp").forward(request, response);
        }
    }
}
