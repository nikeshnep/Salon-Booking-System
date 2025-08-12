package servlet;

import javax.servlet.annotation.WebServlet;

import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

import model.UserDao;

@WebServlet("/DeleteReviewServlet")
public class DeleteReviewServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        String userRole = (session != null) ? (String) session.getAttribute("role") : null;

        // Check if user is admin
        if (userRole == null || !userRole.equalsIgnoreCase("admin")) {
            response.sendRedirect("login.jsp?error=Unauthorized");
            return;
        }

        String ridStr = request.getParameter("rid");
        if (ridStr == null) {
            response.sendRedirect("adminReviewList.jsp?error=Missing review rid");
            return;
        }

        try {
            int rid = Integer.parseInt(ridStr);
            UserDao dao = new UserDao();
            boolean deleted = dao.deleteReview(rid);
            if (deleted) {
                response.sendRedirect("adminReviewList.jsp?msg=Review deleted");
            } else {
                response.sendRedirect("adminReviewList.jsp?error=Failed to delete review");
            }
        } catch (NumberFormatException | SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            response.sendRedirect("adminReviewList.jsp?error=Error occurred");
        }
    }
}
