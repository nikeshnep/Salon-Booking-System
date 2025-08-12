package servlet;
import java.io.*;

import model.UserDao;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/CancelBookingServlet")
public class CancelBookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int bookingId = Integer.parseInt(request.getParameter("booking_id"));

        try {
            UserDao dao = new UserDao();
            int result = dao.deleteBooking(bookingId);
            if (result > 0) {
                response.sendRedirect("ViewBooking.jsp");
            } else {
                response.getWriter().println("Failed to cancel booking.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
