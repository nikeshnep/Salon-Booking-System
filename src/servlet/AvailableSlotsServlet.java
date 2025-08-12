package servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.UserDao;
import java.sql.SQLException;
import model.ServiceBookingRequest;

@WebServlet("/AvailableSlotsServlet")
public class AvailableSlotsServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
        	
            request.setCharacterEncoding("UTF-8");

            // Read JSON body
            BufferedReader reader = request.getReader();
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            String requestBody = sb.toString();
            

            Gson gson = new Gson();
            Map<String, Object> input = gson.fromJson(requestBody, new TypeToken<Map<String, Object>>() {}.getType());
            System.out.println("Received body: " + requestBody);

            String dateStr = (String) input.get("date");
            LocalDate date = LocalDate.parse(dateStr);
            List<Double> serviceIdsRaw = gson.fromJson(gson.toJson(input.get("services")), new TypeToken<List<Double>>() {}.getType());
            List<Double> staffIdsRaw = gson.fromJson(gson.toJson(input.get("staff")), new TypeToken<List<Double>>() {}.getType());

           

            if (serviceIdsRaw.size() != staffIdsRaw.size()) {
                
                response.sendError(400, "Mismatch between number of services and staff.");
                return;
            }

            List<ServiceBookingRequest> bookings = new ArrayList<>();
            UserDao dao = new UserDao();

            for (int i = 0; i < serviceIdsRaw.size(); i++) {
                int serviceId = serviceIdsRaw.get(i).intValue();
                int staffId = staffIdsRaw.get(i).intValue();
                String serviceName = dao.getServiceName(serviceId);
                String staffName = dao.getStaffNameById(staffId);         // ✅ correct method
                double price = dao.getServicePrice(serviceId);
                ServiceBookingRequest booking = new ServiceBookingRequest(serviceId, serviceName, staffId, staffName, price);
                bookings.add(booking);
               
            }

            
            List<LocalTime> availableSlots;
            try {
                availableSlots = dao.findCombinedAvailableSlots(bookings, date);
            } catch (SQLException e) {
                e.printStackTrace();
                response.sendError(500, "Database error while retrieving available time slots.");
                return;
            }

            List<String> timeStrings = availableSlots.stream().map(LocalTime::toString).toList();
            

            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            gson.toJson(Map.of("timeSlots", timeStrings), response.getWriter());

        } catch (Exception e) {
            System.out.println("❌ Server error: " + e.getMessage());
            e.printStackTrace();
            response.sendError(500, "Server error while retrieving available time slots.");
        }
    }
}
