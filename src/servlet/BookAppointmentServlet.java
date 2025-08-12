		package servlet;
		
		import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import model.UserDao;
import model.ServiceBookingRequest;

@WebServlet("/BookAppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setCharacterEncoding("UTF-8");
            
           
            String name = request.getParameter("name");
            String userIdParam = request.getParameter("userId");
            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");
           

            if (userIdParam == null || userIdParam.equals("null") || username == null) {
            	
                request.setAttribute("message", "User not logged in. Please log in again.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            int userId = Integer.parseInt(userIdParam.trim());
            

            
            String servicesRaw = request.getParameter("services");
            String staffRaw = request.getParameter("staff");
            String serviceNamesRaw = request.getParameter("serviceNames");
            String staffNamesRaw = request.getParameter("staffNames");
            String priceRaw = request.getParameter("price");
            
            

            if (servicesRaw == null || staffRaw == null || serviceNamesRaw == null || staffNamesRaw == null || priceRaw == null) {
            	
                request.setAttribute("message", "Missing booking data.");
                request.getRequestDispatcher("AddBookingForm.jsp").forward(request, response);
                return;
            }			

            String[] serviceIds = servicesRaw.split(",");
            String[] staffIds = staffRaw.split(",");
            String[] serviceNames = serviceNamesRaw.split(",");
            String[] staffNames = staffNamesRaw.split(",");
            String[] prices = priceRaw.split(",");
            

            String dateStr = request.getParameter("date");
            String timeStr = request.getParameter("time");

            
            LocalDate date = LocalDate.parse(dateStr);
            LocalTime time = LocalTime.parse(timeStr);

            

            // Step 3: Build booking requests
            if (serviceIds.length != staffIds.length || staffIds.length != serviceNames.length ||
            	    serviceNames.length != staffNames.length || staffNames.length != prices.length) {
            	
                request.setAttribute("message", "Mismatch in service, staff, or name arrays.");
                request.getRequestDispatcher("AddBookingForm.jsp").forward(request, response);
                return;
            }

            List<ServiceBookingRequest> bookings = new ArrayList<>();
            for (int i = 0; i < serviceIds.length; i++) {
                int sid = Integer.parseInt(serviceIds[i].trim());
                int staffId = Integer.parseInt(staffIds[i].trim());
                String serviceName = serviceNames[i].trim();
                String staffName = staffNames[i].trim();
                double price = Double.parseDouble(prices[i].trim());
                
                bookings.add(new ServiceBookingRequest(sid, serviceName, staffId, staffName, price));
            }
            

            // Step 4: Book using UserDao
            UserDao dao = new UserDao();
            
            boolean success = dao.bookMultipleServices(username, name, userId, bookings, date, time);

            if (success) {
                response.sendRedirect("UserDashboard.jsp");
            } else {
                // Get top-rated recommendations
                UserDao dao2 = new UserDao();
                List<String> recommendedServices = dao2.getTopRatedServices(3); // top 3
                List<String> recommendedStaff = dao2.getTopRatedStaff(3);

                request.setAttribute("message", "Booking failed. One or more slots were unavailable.");
                request.setAttribute("recommendedServices", recommendedServices);
                request.setAttribute("recommendedStaff", recommendedStaff);
                
                request.getRequestDispatcher("AddBookingForm.jsp").forward(request, response);
            }


        } catch (Exception e) {
        	
            e.printStackTrace();
            request.setAttribute("message", "Internal error: " + e.getMessage());
            request.getRequestDispatcher("AddBookingForm.jsp").forward(request, response);
        }
    }
}
