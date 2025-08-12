package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import model.UserDao;
import model.Addbooking;

@WebServlet("/UpdateBookingServlet")
public class UpdateBookingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");

        try {
            int bid = Integer.parseInt(request.getParameter("bid"));
            String username = request.getParameter("username");
            String name = request.getParameter("name");
            String service = request.getParameter("service");
            String staff = request.getParameter("staff"); // if staff is editable
            String date = request.getParameter("date");
            String time = request.getParameter("time");
            String price = request.getParameter("price");
            String status = request.getParameter("status");

            // Create Addbooking object
            Addbooking booking = new Addbooking();
            booking.setBid(bid);
            booking.setUsername(username);
            booking.setName(name);
            booking.setService(service);
            booking.setStaff(staff);
            booking.setDate(date);
            booking.setTime(time);
            booking.setPrice(price);
            booking.setStatus(status);

            UserDao dao = new UserDao();
            int result = dao.updateBookingData(booking);  // update method should accept Addbooking object

            if (result > 0) {
                request.setAttribute("message", "Booking updated successfully!");
                response.sendRedirect("ManageBooking.jsp");
            } else {
                request.setAttribute("message", "❌ Failed to update booking.");
                request.getRequestDispatcher("UpdateBooking.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "❌ Error: " + e.getMessage());
            request.getRequestDispatcher("UpdateBooking.jsp").forward(request, response);
        }
    }
}
