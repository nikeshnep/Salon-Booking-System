package servlet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import javax.servlet.http.HttpSession;

import model.Review;
import model.UserDao;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/SubmitReviewServlet")
public class SubmitReviewServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int booking_id = Integer.parseInt(request.getParameter("booking_id"));
            int service_id = Integer.parseInt(request.getParameter("service_id"));
            int staff_id = Integer.parseInt(request.getParameter("staff_id"));
            int rating = Integer.parseInt(request.getParameter("rating"));
            int rid = Integer.parseInt(request.getParameter("rid"));
            String comment = request.getParameter("comment");

            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");

            UserDao dao = new UserDao();
            int id = dao.getIdByUsername(username);

            if (dao.hasUserReviewed(booking_id, id)) {
                response.sendRedirect("ViewBooking.jsp?error=You already reviewed this booking");
                return;
            }
            Review review = new Review(booking_id, service_id, staff_id, id, rating, rid, comment);
            boolean result = dao.saveReview(review);

            if (result) {
                response.sendRedirect("ViewBooking.jsp?msg=Review submitted");
            } else {
                response.sendRedirect("ViewBooking.jsp?error=Review failed");
            }

        } catch (SQLException | ClassNotFoundException | NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("ViewBooking.jsp?error=Review failed due to error");
        }
    }
}
