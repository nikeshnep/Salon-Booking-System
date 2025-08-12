package servlet;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import model.UserDao;
import model.MyUser;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String username = request.getParameter("uname");
        String password = request.getParameter("upass");

        try {
            UserDao dao = new UserDao();

            // Try user login
            MyUser user = dao.getUserByCredentials(username, password);

            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("username", user.getUsername());
                session.setAttribute("name", user.getName());
                session.setAttribute("userId", user.getBid());
                session.setAttribute("role", "user"); // Optional
                response.sendRedirect(request.getContextPath() + "/UserDashboard.jsp");
                return;
            }

            // Try admin login
            boolean isAdmin = dao.checkAdminLogin(username, password);

            if (isAdmin) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", "admin");
                response.sendRedirect(request.getContextPath() + "/AdminDashboard.jsp");
                return;
            }

            // If neither user nor admin
            request.setAttribute("message", "❌ Invalid username or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("message", "⚠️ Internal error occurred. Please try again.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
