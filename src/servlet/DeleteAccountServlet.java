package servlet;

import model.UserDao;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/DeleteAccountServlet")
public class DeleteAccountServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get username from session (not from form input for security)
        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("username") : null;

        if (username == null) {
            response.sendRedirect("login.jsp?error=not_logged_in");
            return;
        }

        try {
        	UserDao dao = new UserDao();
            boolean success = dao.deleteUserByUsername(username);

            if (success) {
                // Invalidate session and redirect
                session.invalidate();
                response.sendRedirect("login.jsp?deleted=true");
            } else {
                response.sendRedirect("deleteAccount.jsp?error=not_deleted");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("deleteAccount.jsp?error=exception");
        }
    }
}
