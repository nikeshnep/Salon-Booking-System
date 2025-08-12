package servlet;
import java.io.*;


import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class DeleteBookingServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int bid = Integer.parseInt(request.getParameter("bid"));

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/salon", "root", "");
            PreparedStatement pst = con.prepareStatement("DELETE FROM bookings WHERE bid=?");
            pst.setInt(1, bid);
            pst.executeUpdate();
            response.sendRedirect("ManageBooking.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
