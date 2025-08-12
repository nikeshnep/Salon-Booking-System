package servlet;

import model.UserDao;
import java.util.HashMap;
import java.util.Map;

import model.Staff;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.DBUtil;
import java.util.Collections;


import javax.servlet.annotation.WebServlet;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/GetStaffByService")
public class GetStaffByService extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String servicesStr = request.getParameter("services");

        if (servicesStr == null || servicesStr.trim().isEmpty()) {
            response.setContentType("application/json");
            response.getWriter().write("{}"); // return empty JSON object
            return;
        }

        String[] serviceIds = servicesStr.split(",");
        Map<String, List<Staff>> serviceStaffMap = new HashMap<>();

        try (Connection con = DBUtil.getConnection()) {
            for (String serviceId : serviceIds) {
                int sid = Integer.parseInt(serviceId.trim());
                String query = "SELECT s.staff_id, s.sname FROM staff s " +
                               "JOIN staff_services ss ON s.staff_id = ss.staff_id " +
                               "WHERE ss.service_id = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, sid);
                ResultSet rs = ps.executeQuery();

                List<Staff> staffList = new ArrayList<>();
                while (rs.next()) {
                    Staff staff = new Staff();
                    staff.setStaff_id(rs.getInt("staff_id"));
                    staff.setSname(rs.getString("sname"));
                    staffList.add(staff);
                }
                serviceStaffMap.put(String.valueOf(sid), staffList);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"Internal Server Error\"}");
            return;
        }

        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        Gson gson = new GsonBuilder().create();
        out.print(gson.toJson(serviceStaffMap));
        out.flush();
    }
}


