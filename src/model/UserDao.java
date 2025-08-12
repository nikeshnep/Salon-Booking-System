package model;
import java.util.Map;

import java.util.HashMap;

import java.util.List;
import model.Addbooking;
import java.sql.*;

import java.util.ArrayList;
import java.util.Arrays;

import java.time.LocalDate;
import java.time.LocalTime;
import java.sql.Connection;
import java.sql.Time;

import java.sql.Date;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class UserDao{

		
		private String url="jdbc:mysql://localhost:3306/salondb";
		private String uname="root";
		private String pass= "";
		private Connection con;
	private Connection getConnection() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		con=DriverManager.getConnection(url,uname,pass);
		
		return con;
	}
		
		
		public int reguser(MyUser u) throws ClassNotFoundException, SQLException
		{
			con = getConnection();
			String sql = "insert into booking_tbl(username, name, email, password) values(?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql,ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			ps.setString(1,u.getUsername());
			ps.setString(2,u.getName());
			ps.setString(3,u.getEmail());
			ps.setString(4,u.getPass());
			
			int a = ps.executeUpdate();	
			return a;
		}
		public String getNameByUsername(String username) throws ClassNotFoundException, SQLException {
		    String sql = "SELECT name FROM booking_tbl WHERE username = ?";
		    Connection con = getConnection();
		    PreparedStatement ps = con.prepareStatement(sql);
		    ps.setString(1, username);
		    ResultSet rs = ps.executeQuery();
		    if (rs.next()) {
		        return rs.getString("name");
		    }
		    return null;
		}
		public boolean checkEmail(String email) throws ClassNotFoundException, SQLException
		{
			con = getConnection();
			String sql = "SELECT * FROM booking_tbl WHERE email =?";
			PreparedStatement ps = con.prepareStatement(sql,ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			
			ps.setString(1,email);
			
			
			ResultSet rs = ps.executeQuery();
			boolean a = rs.absolute(1);
//			PreparedStatement ps = getConnection().prepareStatement(arg0);
//			return ps.executeUpdate();
			return a;
		}
		public MyUser getUserByCredentials(String username, String pass) throws ClassNotFoundException, SQLException {
		    String sql = "SELECT * FROM booking_tbl WHERE username=? and password=?";
		    PreparedStatement ps = getConnection().prepareStatement(sql);
		    ps.setString(1, username);
		    ps.setString(2, pass);
		    
		    ResultSet rs = ps.executeQuery();
		    if (rs.next()) {
		        MyUser user = new MyUser();
		        user.setBid(rs.getInt("id")); // your primary key
		        user.setUsername(rs.getString("username"));
		        user.setName(rs.getString("name"));
		        return user;
		    }
		    return null;
		}
		
		public boolean checkAdminLogin(String username, String password) {
		    boolean a = false;
		    try {
		        String sql = "SELECT * FROM adminlogin WHERE username=? and password=?";
		        PreparedStatement ps = getConnection().prepareStatement(sql);
		        ps.setString(1, username);
		        ps.setString(2, password);

		        ResultSet rs = ps.executeQuery();
		        a = rs.next(); // use rs.next() instead of rs.absolute(1)
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return a;
		}

		
		public int addservice(Addbooking u) throws ClassNotFoundException, SQLException //user vala booking
		{
			con = getConnection();
			String sql = "insert into bookings(username, name, service, staff, date, price, time) values(?,?,?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql,ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			ps.setString(1,u.getUsername());
			ps.setString(2,u.getName());
			ps.setString(3,u.getService());
			ps.setString(4,u.getStaff());
			ps.setString(5,u.getDate());
			ps.setString(6,u.getPrice());
			ps.setString(7,u.getTime());
			
			int a = ps.executeUpdate();	
			return a;
		}
		
		
		public java.util.List<Addbooking> viewAllBooking() throws ClassNotFoundException, SQLException
		{
			String sql="SELECT booking_id, name, service, staff, date, time, price FROM bookings";
			PreparedStatement ps=getConnection().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			ResultSet rs=ps.executeQuery();
			
			java.util.List<Addbooking> ul=new ArrayList<Addbooking>();
			
			
			while(rs.next())
			{
				Addbooking p =new Addbooking();
				p.setBid(rs.getInt("booking_id"));				
				p.setName(rs.getString("name"));
				p.setService(rs.getString("service"));
				p.setStaff(rs.getString("staff"));
				p.setDate(rs.getString("date"));				
				p.setTime(rs.getString("time"));	
				p.setPrice(rs.getString("price"));
				ul.add(p);
			}
			

			return ul;
		}
		
		
		public List<Addbooking> viewUserBooking(String username) throws ClassNotFoundException, SQLException {
		    String sql = "SELECT * FROM bookings WHERE Username = ?";
		    List<Addbooking> ul = new ArrayList<>();

		    try (
		        Connection con = getConnection();
		        PreparedStatement ps = con.prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE)
		    ) {
		        ps.setString(1, username);
		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            Addbooking p = new Addbooking();
		            p.setBid(rs.getInt("booking_id"));
		            p.setUsername(rs.getString("username"));
		            p.setName(rs.getString("name"));
		            p.setService(rs.getString("service"));
		            p.setStaff(rs.getString("staff")); // ✅ Add staff column
		            p.setDate(rs.getString("date"));
		            p.setPrice(rs.getString("price"));
		            p.setTime(rs.getString("time"));
		            p.setStatus(rs.getString("status"));
		            ul.add(p);
		        }
		    }

		    return ul;
		}

		public int deleteBooking(int booking_id) throws ClassNotFoundException, SQLException {
		    String sql = "DELETE FROM bookings WHERE booking_id = ?";
		    PreparedStatement ps = getConnection().prepareStatement(sql);
		    ps.setInt(1, booking_id);
		    return ps.executeUpdate();
		}

		
		public Addbooking updateBooking(int booking_id) throws ClassNotFoundException, SQLException
		{
			String sql="SELECT * FROM bookings where booking_id=?";
			PreparedStatement ps=getConnection().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
		    ps.setInt(1, booking_id);
		
			ResultSet a=ps.executeQuery();
			
			a.absolute(1);
			
			Addbooking p = new Addbooking();
			
			p.setBid(a.getInt(1));
			p.setUsername(a.getString(2));
			p.setName(a.getString(3));
			p.setService(a.getString(4));
			p.setDate(a.getString(5));
			p.setPrice(a.getString(6));
			p.setTime(a.getString(7));
			p.setStatus(a.getString("status"));
		
			return p;
		}
		
		public int updateBookingData(Addbooking booking) {
		    String sql = "UPDATE bookings SET name=?, service=?, staff=?, date=?, time=?, price=?, status=? WHERE bid=?";
		    try (Connection con = getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setString(1, booking.getName());
		        ps.setString(2, booking.getService());
		        ps.setString(3, booking.getStaff());
		        ps.setString(4, booking.getDate());
		        ps.setString(5, booking.getTime());
		        ps.setString(6, booking.getPrice());
		        ps.setString(7, booking.getStatus());
		        ps.setInt(8, booking.getBid());

		        return ps.executeUpdate();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return 0;
		}

		
		
		public int AddServices(AddServices u) throws ClassNotFoundException, SQLException
		{
			con = getConnection();
			String sql = "insert into services(name, price, imagePath) values(?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql,ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			ps.setString(1,u.getServiceName());
			ps.setString(2,u.getServicePrice());
			ps.setString(3, u.getImagePath());
			
			
			int a = ps.executeUpdate();	
			return a;
		}
		
		// Get service by ID
		public AddServices getServiceById(int service_id) throws ClassNotFoundException, SQLException {
		    String sql = "SELECT * FROM services WHERE service_id=?";
		    PreparedStatement ps = getConnection().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
		    ps.setInt(1, service_id);
		    ResultSet rs = ps.executeQuery();
		    
		    if (rs.next()) {
		        AddServices s = new AddServices();
		        s.setSid(rs.getInt("service_id"));
		        s.setServiceName(rs.getString("name"));
		        s.setServicePrice(rs.getString("price"));
		        s.setImagePath(rs.getString("imagePath"));
		        return s;
		    }
		    
		    return null;
		}
		public int getServiceIdByName(String serviceName) {
		    int serviceId = -1;
		    try (Connection con = getConnection()) {
		        String sql = "SELECT service_id FROM services WHERE serviceName = ?";
		        PreparedStatement ps = con.prepareStatement(sql);
		        ps.setString(1, serviceName);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            serviceId = rs.getInt("service_id");
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return serviceId;
		}
		
		

		
		// Update service by ID
		public int updateService(int service_id, String name, String price) throws ClassNotFoundException, SQLException {
		    String sql = "UPDATE services SET name = ?, price = ? WHERE service_id = ?";
		    PreparedStatement ps = getConnection().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
		    
		    ps.setString(1, name);
		    ps.setString(2, price);
		    ps.setInt(3, service_id);

		    int rowsUpdated = ps.executeUpdate();
		    return rowsUpdated;
		}


		// Delete service by ID
		public int deleteServiceById(int service_id) throws ClassNotFoundException, SQLException {
		    String sql = "DELETE FROM services WHERE service_id=?";
		    PreparedStatement ps = getConnection().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
		    ps.setInt(1, service_id);
		    
		    int rowsAffected = ps.executeUpdate();
		    return rowsAffected;
		}
		
		public List<AddServices> getAllServices() throws SQLException, ClassNotFoundException {
		    List<AddServices> list = new ArrayList<>();
		    String sql = "SELECT * FROM services";
		    Connection conn = getConnection();
		    PreparedStatement ps = conn.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {
		        AddServices s = new AddServices();
		        s.setSid(rs.getInt("service_id")); 
		        s.setServiceName(rs.getString("name"));
		        s.setServicePrice(rs.getString("price"));
		        s.setImagePath(rs.getString("imagePath"));
		        list.add(s);
		    }
		    return list;
		}
		public BookingSuggestion suggestBooking(String serviceId, String requestedDate, String requestedTime)throws SQLException {
		    int serviceIdInt = Integer.parseInt(serviceId);  // convert String to int
		    int serviceDuration = getServiceDuration(serviceIdInt);
		    List<Staff> availableStaff = getAllAvailableStaff();

		    LocalDate date = LocalDate.parse(requestedDate);
		    LocalTime time = LocalTime.parse(requestedTime);

		    for (Staff staff : availableStaff) {
		        if (isSlotAvailable(staff.getStaff_id(), requestedDate, requestedTime, serviceDuration)) {
		            return new BookingSuggestion(staff, date, time);
		        } else {
		            // Search next available slot
		            String nextTime = findNextAvailableSlot(staff.getStaff_id(), requestedDate, requestedTime, serviceDuration);
		            if (nextTime != null) {
		                LocalTime nextLocalTime = LocalTime.parse(nextTime);
		                return new BookingSuggestion(staff, date, nextLocalTime);
		            }	
		        }
		    }

		    return null; // No slot found
		}

	    // Implement this method to fetch the duration of a service by its ID from the database
	    

	    // Implement this method to get all available staff
	    private List<Staff> getAllAvailableStaff() {
	        // Your DB code here
	        return null; // placeholder
	    }

	    // Check if the staff has availability at the given date and time for the duration
	    private boolean isSlotAvailable(int staffId, String date, String time, int duration) {
	        // Your logic here
	        return false; // placeholder
	    }

	    // Find next available time slot for the staff on the given date after the requested time
	    private String findNextAvailableSlot(int staffId, String date, String time, int duration) {
	        // Your logic here
	        return null; // placeholder
	    }
		
		
		
	    public boolean bookMultipleServices(String username,String name, int userId, List<ServiceBookingRequest> bookings, LocalDate date, LocalTime startTime) {
	        try (Connection con = getConnection()) {
	            con.setAutoCommit(false);  // Start transaction

	            LocalTime currentStartTime = startTime;

	            for (ServiceBookingRequest req : bookings) {
	                int duration = getServiceDuration(req.serviceId);
	                
	                // Check staff availability
	                List<Integer> available = getAvailableStaff(date, currentStartTime, duration);
	                
	                if (!available.contains(req.staffId)) {
	                    System.out.println("🚫 Staff " + req.staffId + " is not available at " + currentStartTime);
	                    LocalTime nextAvailable = findNextAvailableSlot(req.serviceId, date, currentStartTime);
	                    
	                    if (nextAvailable == null) {
	                        
	                        con.rollback();
	                        return false;
	                    }
	                    currentStartTime = nextAvailable;
	                }

	                // Insert booking
	                String sql = "INSERT INTO bookings (service_id, service, id, username, staff_id, date, time, name, staff, price, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	                PreparedStatement ps = con.prepareStatement(sql);
	                ps.setInt(1, req.serviceId);
	                ps.setString(2, req.serviceName);
	                ps.setInt(3, userId);
	                ps.setString(4, username);
	                ps.setInt(5, req.staffId);
	                ps.setDate(6, Date.valueOf(date));
	                ps.setTime(7, Time.valueOf(currentStartTime));
	                ps.setString(8, name);
	                ps.setString(9, req.staffName);
	                ps.setDouble(10, req.price);     // ✅ price inserted here
	                ps.setString(11, "Pending");
	                int result = ps.executeUpdate();
	                

	                // Increment time
	                currentStartTime = currentStartTime.plusMinutes(duration + 5);  // optional buffer
	            }

	            con.commit();
	            
	            return true;

	        } catch (Exception e) {
	            
	            e.printStackTrace();
	            return false;
	        }
	    }




	    // You still need to implement these:
			public List<Integer> getAvailableStaff(LocalDate date, LocalTime time, int duration) {
			    List<Integer> staffIds = new ArrayList<>();
			    try (Connection con = getConnection()) {
			        String sql = "SELECT staff_id FROM staff WHERE staff_id NOT IN ( " +
			                     "SELECT staff_id FROM bookings " +
			                     "WHERE date = ? AND " +
			                     "((time <= ? AND ADDTIME(time, SEC_TO_TIME(? * 60)) > ?) " +
			                     "OR (time < ADDTIME(?, SEC_TO_TIME(? * 60)) AND time >= ?)))";			        
			        PreparedStatement ps = con.prepareStatement(sql);
			        ps.setDate(1, Date.valueOf(date));
			        ps.setTime(2, Time.valueOf(time));
			        ps.setInt(3, duration);
			        ps.setTime(4, Time.valueOf(time));
			        ps.setTime(5, Time.valueOf(time));
			        ps.setInt(6, duration);
			        ps.setTime(7, Time.valueOf(time));
			        ResultSet rs = ps.executeQuery();
			        while (rs.next()) {
			            staffIds.add(rs.getInt("staff_id"));
			        }
			        System.out.println("👥 getAvailableStaff() returned: " + staffIds);
			    } catch (Exception e) {
			        e.printStackTrace();
			    }
			    return staffIds;			    
			}
			
			public List<LocalTime> findCombinedAvailableSlots(List<ServiceBookingRequest> bookings, LocalDate date) throws SQLException {			    
			    List<LocalTime> validSlots = new ArrayList<>();
			    LocalTime open = LocalTime.of(10, 0);
			    LocalTime close = LocalTime.of(17, 0);
			    int totalDuration = totalDuration(bookings);			   
			    for (LocalTime slot = open; !slot.plusMinutes(totalDuration).isAfter(close); slot = slot.plusMinutes(30)) {
			    	if (date.equals(LocalDate.now()) && slot.isBefore(LocalTime.now())) {
			            continue;
			        }
			        boolean allAvailable = true;
			        LocalTime currentStart = slot;			       
			        for (ServiceBookingRequest req : bookings) {
			            int duration = getServiceDuration(req.getServiceId());
			            List<LocalTime> staffSlots = getAvailableTimeSlotsForStaff(req.getStaffId(), date, duration);		            
			            if (staffSlots == null || !staffSlots.contains(currentStart)) {
			                allAvailable = false;
			                System.out.println("❌ Not available for staff " + req.getStaffId() + " at " + currentStart);
			                break;
			            }
			            currentStart = currentStart.plusMinutes(duration);
			        }
			        if (allAvailable) {			            
			            validSlots.add(slot);
			        }
			    }			    
			    return validSlots;
			}

			private int totalDuration(List<ServiceBookingRequest> bookings) throws SQLException {
			    int sum = 0;
			    for (ServiceBookingRequest req : bookings) {
			        int dur = getServiceDuration(req.getServiceId());
			        
			        sum += dur;
			    }
			    return sum;
			}


			

		



		public LocalTime findNextAvailableSlot(int service_id, LocalDate date, LocalTime currentTime)throws SQLException {
		    int duration = getServiceDuration(service_id);		    
		    LocalTime startTime = LocalTime.of(9, 0);   
		    LocalTime endTime = LocalTime.of(18, 0);   
		    LocalTime nextTime = currentTime; 
		    while (!nextTime.plusMinutes(duration).isAfter(endTime)) {
		        List<Integer> availableStaff = getAvailableStaff(date, nextTime, duration);
		        if (!availableStaff.isEmpty()) {
		            return nextTime;  
		        }
		        nextTime = nextTime.plusMinutes(30);
		    }
		    return null; 
		}


	   

		
			
		
		// In UserDao.java
		public int getServiceDuration(int service_id) throws SQLException {		  
		    String sql = "SELECT duration_minutes FROM services WHERE service_id = ?";
		    try (Connection conn = getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql)) {
		        ps.setInt(1, service_id);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            int duration = rs.getInt("duration_minutes");		            
		            return duration;
		        } else {
		            System.out.println("⚠️ No duration found for service_id=" + service_id);
		        }
		    } catch (ClassNotFoundException e) {
		        e.printStackTrace();
		    }
		    return 0;  
		}


		
		// Get all staff
		public List<Staff> getAllStaff() {
		    List<Staff> staffList = new ArrayList<>();
		    String query = "SELECT s.staff_id, s.sname FROM staff s";
		    try (Connection conn = getConnection();
		         PreparedStatement ps = conn.prepareStatement(query);
		         ResultSet rs = ps.executeQuery()) {
		        while (rs.next()) {
		            int staffId = rs.getInt("staff_id");
		            String sname = rs.getString("sname");
		            Staff staff = new Staff();
		            staff.setStaff_id(staffId);
		            staff.setSname(sname);		            
		            List<String> services = getServicesForStaff(staffId);
		            staff.setSpecialization(services);

		            staffList.add(staff);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return staffList;
		}


		private List<String> getServicesForStaff(int staffId) {
		    List<String> services = new ArrayList<>();
		    String query = "SELECT s.name FROM services s " +
	                   "JOIN staff_services ss ON s.service_id = ss.service_id " +
	                   "WHERE ss.staff_id = ?";
		    try (Connection conn = getConnection();
		         PreparedStatement ps = conn.prepareStatement(query)) {
		        ps.setInt(1, staffId);
		        try (ResultSet rs = ps.executeQuery()) {
		            while (rs.next()) {
		                services.add(rs.getString("name"));
		            }
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    System.out.println("Services for staff ID " + staffId + ": " + services);
		    return services;
		}

		// ✅ Get staff name by ID
		public String getStaffNameById(int staffId) throws SQLException, ClassNotFoundException {
		    String sql = "SELECT sname FROM staff WHERE staff_id = ?";
		    try (Connection con = getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setInt(1, staffId);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            return rs.getString("sname");
		        }
		    }
		    return "Unknown";
		}

		// ✅ Get service price by service ID
		public double getServicePrice(int serviceId) throws SQLException, ClassNotFoundException {
		    String sql = "SELECT price FROM services WHERE service_id = ?";
		    try (Connection con = getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {
		        ps.setInt(1, serviceId);
		        ResultSet rs = ps.executeQuery();
		        if (rs.next()) {
		            return rs.getDouble("price");
		        }
		    }
		    return 0.0;
		}




		// Get staff by ID
		public Staff getStaffById(int staffId) {
		    Staff staff = null;
		    String sql = "SELECT s.staff_id, s.sname, " +
		                 "GROUP_CONCAT(sv.service_name SEPARATOR ', ') AS services " +
		                 "FROM staff s " +
		                 "LEFT JOIN staff_services ss ON s.staff_id = ss.staff_id " +
		                 "LEFT JOIN services sv ON ss.service_id = sv.service_id " +
		                 "WHERE s.staff_id = ? " +
		                 "GROUP BY s.staff_id, s.sname";

		    try (Connection con = getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setInt(1, staffId);
		        ResultSet rs = ps.executeQuery();

		        if (rs.next()) {
		            staff = new Staff();
		            staff.setStaff_id(rs.getInt("staff_id"));
		            staff.setSname(rs.getString("sname"));

		            // Parse comma-separated services to list
		            String servicesString = rs.getString("services");
		            List<String> servicesList = new ArrayList<>();
		            if (servicesString != null && !servicesString.isEmpty()) {
		                servicesList = Arrays.asList(servicesString.split(",\\s*"));
		            }
		            staff.setSpecialization(servicesList);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return staff;
		}




		// Add new staff
		public int addStaff(Staff staff, List<Integer> serviceIds) {
		    String insertStaffSql = "INSERT INTO staff (sname) VALUES (?)";
		    String insertMappingSql = "INSERT INTO staff_services (staff_id, service_id) VALUES (?, ?)";
		    
		    try (Connection con = getConnection();
		         PreparedStatement psStaff = con.prepareStatement(insertStaffSql, Statement.RETURN_GENERATED_KEYS)) {
		        
		        psStaff.setString(1, staff.getSname());
		        int rowsInserted = psStaff.executeUpdate();

		        if (rowsInserted > 0) {
		            try (ResultSet rs = psStaff.getGeneratedKeys()) {
		                if (rs.next()) {
		                    int staffId = rs.getInt(1);

		                    try (PreparedStatement psMap = con.prepareStatement(insertMappingSql)) {
		                        for (int serviceId : serviceIds) {
		                            psMap.setInt(1, staffId);
		                            psMap.setInt(2, serviceId);
		                            psMap.addBatch();
		                        }
		                        psMap.executeBatch();
		                    }
		                }
		            }
		        }
		        return rowsInserted;
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return 0;
		}




		// Update staff
		public int updateStaff(Staff staff, List<Integer> serviceIds) {
		    String updateStaffSql = "UPDATE staff SET sname = ? WHERE staff_id = ?";
		    String deleteOldMap = "DELETE FROM staff_services WHERE staff_id = ?";
		    String insertNewMap = "INSERT INTO staff_services (staff_id, service_id) VALUES (?, ?)";

		    try (Connection con = getConnection()) {
		        // Update staff name
		        try (PreparedStatement psUpdate = con.prepareStatement(updateStaffSql)) {
		            psUpdate.setString(1, staff.getSname());
		            psUpdate.setInt(2, staff.getStaff_id());
		            psUpdate.executeUpdate();
		        }

		        // Remove old mappings
		        try (PreparedStatement psDelete = con.prepareStatement(deleteOldMap)) {
		            psDelete.setInt(1, staff.getStaff_id());
		            psDelete.executeUpdate();
		        }

		        // Insert new mappings
		        try (PreparedStatement psInsert = con.prepareStatement(insertNewMap)) {
		            for (int serviceId : serviceIds) {
		                psInsert.setInt(1, staff.getStaff_id());
		                psInsert.setInt(2, serviceId);
		                psInsert.addBatch();
		            }
		            psInsert.executeBatch();
		        }

		        return 1;
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return 0;
		}
		
		public List<Staff> getStaffByServiceId(String serviceId) {
		    List<Staff> staffList = new ArrayList<>();
		    String sql = "SELECT s.staff_id, s.sname FROM staff s "
		               + "JOIN staff_services ss ON s.staff_id = ss.staff_id "
		               + "WHERE ss.service_id = ?";

		    try (Connection con = getConnection();
		         PreparedStatement ps = con.prepareStatement(sql)) {

		        ps.setString(1, serviceId);
		        ResultSet rs = ps.executeQuery();

		        while (rs.next()) {
		            int staffId = rs.getInt("staff_id");
		            Staff staff = new Staff();
		            staff.setStaff_id(staffId);
		            staff.setSname(rs.getString("sname"));

		            // ✅ Fetch specialization list
		            List<String> specialization = getServicesForStaff(staffId);
		            staff.setSpecialization(specialization);

		            staffList.add(staff);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return staffList;
		}





		// Delete staff
		public int deleteStaff(int staffId) {
		    String deleteMapping = "DELETE FROM staff_services WHERE staff_id = ?";
		    String deleteStaff = "DELETE FROM staff WHERE staff_id = ?";

		    try (Connection con = getConnection()) {
		        try (PreparedStatement ps1 = con.prepareStatement(deleteMapping)) {
		            ps1.setInt(1, staffId);
		            ps1.executeUpdate();
		        }

		        try (PreparedStatement ps2 = con.prepareStatement(deleteStaff)) {
		            ps2.setInt(1, staffId);
		            ps2.executeUpdate();
		        }

		        return 1;
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return 0;
		}

		
		
		public List<Customer> getAllCustomers() {
		    List<Customer> list = new ArrayList<>();
		    try (Connection conn = getConnection();
		         PreparedStatement ps = conn.prepareStatement("SELECT * FROM booking_tbl");
		         ResultSet rs = ps.executeQuery()) {
		        while (rs.next()) {
		            Customer c = new Customer();
		            c.setId(rs.getInt("id"));
		            c.setUsername(rs.getString("username"));
		            c.setFullName(rs.getString("name"));
		            c.setEmail(rs.getString("email"));
		            c.setPhone(rs.getString("phone"));
		            list.add(c);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return list;
		}
		
		public Customer getCustomerById(int id) {
	        Customer c = null;
	        String sql = "SELECT * FROM booking_tbl WHERE id = ?";
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                c = new Customer();
	                c.setId(rs.getInt("id"));
	                c.setUsername(rs.getString("username"));
	                c.setFullName(rs.getString("name"));
	                c.setEmail(rs.getString("email"));
	                c.setPhone(rs.getString("phone"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return c;
	    }

	    public boolean deleteCustomer(int id) {
	        String sql = "DELETE FROM booking_tbl WHERE id = ?";
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, id);
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    public boolean updateCustomer(Customer c) {
	        String sql = "UPDATE booking_tbl SET username=?, name=?, email=?, phone=? WHERE id=?";
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setString(1, c.getUsername());
	            ps.setString(2, c.getFullName());
	            ps.setString(3, c.getEmail());
	            ps.setString(4, c.getPhone());
	            ps.setInt(5, c.getId());
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public List<Staff> getStaffByService(int serviceId) {
	        List<Staff> list = new ArrayList<>();
	        String sql = "SELECT s.staff_id, s.sname FROM staff s " +
	                     "JOIN staff_services ss ON s.staff_id = ss.staff_id " +
	                     "WHERE ss.service_id = ?";
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {
	            ps.setInt(1, serviceId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Staff staff = new Staff();
	                staff.setStaff_id(rs.getInt("staff_id"));
	                staff.setSname(rs.getString("sname"));
	                list.add(staff);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
	    
	    public List<Staff> getStaffByServiceId(int serviceId) {
	        List<Staff> staffList = new ArrayList<>();
	        String query = "SELECT s.staff_id, s.sname FROM staff s " +
	                       "JOIN staff_services ss ON s.staff_id = ss.staff_id " +
	                       "WHERE ss.service_id = ?";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setInt(1, serviceId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Staff staff = new Staff();
	                staff.setStaff_id(rs.getInt("staff_id"));
	                staff.setSname(rs.getString("sname"));
	                staffList.add(staff);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return staffList;
	    }

	    
	    public boolean isStaffAvailable(int staff_id, LocalDate date, LocalTime startTime, int duration) {
	        String query = "SELECT COUNT(*) FROM bookings " +
	                       "WHERE staff_id = ? AND date = ? " +
	                       "AND (time < ? AND ADDTIME(time, SEC_TO_TIME(? * 60)) > ?)";
	        try (Connection con = getConnection();
	             PreparedStatement ps = con.prepareStatement(query)) {
	            ps.setInt(1, staff_id);
	            ps.setDate(2, Date.valueOf(date));
	            ps.setTime(3, Time.valueOf(startTime.plusMinutes(duration))); 
	            ps.setInt(4, duration);
	            ps.setTime(5, Time.valueOf(startTime)); 
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                int count = rs.getInt(1);
	                return count == 0; 
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false; 
	    }

	    public boolean isTimeSlotAvailable(LocalDate date, LocalTime time, int service_id)throws SQLException {
	        int duration = getServiceDuration(service_id);
	        List<Integer> staffList = getAvailableStaff(date, time, duration);
	        return !staffList.isEmpty();
	    }



	    
	    public List<LocalTime> getAvailableTimeSlotsForStaff(int staffId, LocalDate date, int duration) throws SQLException {
	        System.out.println("🔍 Checking available time slots for staffId=" + staffId + ", date=" + date + ", duration=" + duration + " minutes");

	        List<LocalTime> available = new ArrayList<>();
	        LocalTime start = LocalTime.of(10, 0);
	        LocalTime end = LocalTime.of(17, 0);

	        List<LocalTime> booked = new ArrayList<>();
	        String sql = "SELECT time FROM bookings WHERE staff_id = ? AND date = ?";

	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, staffId);
	            ps.setDate(2, java.sql.Date.valueOf(date));
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                LocalTime bookedTime = rs.getTime("time").toLocalTime();
	                booked.add(bookedTime);
	                System.out.println("⏰ Booked slot found: " + bookedTime);
	            }
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
	        }

	        while (start.plusMinutes(duration).isBefore(end.plusSeconds(1))) {
	            boolean conflict = false;
	            LocalTime proposedEnd = start.plusMinutes(duration);

	            for (LocalTime b : booked) {
	                LocalTime bookedEnd = b.plusMinutes(duration);
	                if (start.isBefore(bookedEnd) && b.isBefore(proposedEnd)) {
	                    conflict = true;
	                    System.out.println("❌ Conflict detected: proposed start=" + start + ", conflicts with booked=" + b);
	                    break;
	                }
	            }

	            if (!conflict) {
	                System.out.println("✅ Slot available: " + start);
	                available.add(start);
	            }
	            start = start.plusMinutes(30);
	        }


	        System.out.println("✅ Total available slots found: " + available.size());
	        return available;
	    }

	    
	    public String getServiceName(int serviceId) throws SQLException {
	        String sql = "SELECT name FROM services WHERE service_id = ?";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, serviceId);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                return rs.getString("name");
	            }
	        }catch (ClassNotFoundException e) {
	            e.printStackTrace(); // or use a logger
	        }
	        return "";
	    }
	    
	    
	    public List<Integer> getServiceIdsByStaffId(int staffId) {
	        List<Integer> serviceIds = new ArrayList<>();
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement("SELECT service_id FROM staff_services WHERE staff_id = ?")) {
	            ps.setInt(1, staffId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                serviceIds.add(rs.getInt("service_id"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return serviceIds;
	    }




	 // 1. Count today's bookings
	    public int getTodaySale() throws SQLException, ClassNotFoundException {
	        String sql = "SELECT COUNT(*) FROM bookings WHERE date = CURDATE()";
	        PreparedStatement ps = getConnection().prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return rs.getInt(1);
	        return 0;
	    }

	    // 2. Count total bookings
	    public int getTotalSale() throws SQLException, ClassNotFoundException {
	        String sql = "SELECT COUNT(*) FROM bookings";
	        PreparedStatement ps = getConnection().prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return rs.getInt(1);
	        return 0;
	    }

	    // 3. Sum today's revenue
	    public double getTodayRevenue() throws SQLException, ClassNotFoundException {
	        String sql = "SELECT SUM(price) FROM bookings WHERE date = CURDATE()";
	        PreparedStatement ps = getConnection().prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return rs.getDouble(1);
	        return 0.0;
	    }

	    // 4. Sum all-time revenue
	    public double getTotalRevenue() throws SQLException, ClassNotFoundException {
	        String sql = "SELECT SUM(price) FROM bookings";
	        PreparedStatement ps = getConnection().prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) return rs.getDouble(1);
	        return 0.0;
	    }

	    public double getTotalBookingPriceByUser(int userId) throws SQLException, ClassNotFoundException {
	        double total = 0;
	        String sql = "SELECT SUM(price) AS total_price FROM bookings WHERE id = ?";

	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, userId);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                total = rs.getDouble("total_price");
	            }
	        }
	        return total;
	    }
	    
	    
	    public boolean saveReview(Review review) throws SQLException, ClassNotFoundException {
	        String sql = "INSERT INTO reviews (booking_id, service_id, staff_id, id, rating, comment) VALUES (?, ?, ?, ?, ?, ?)";
	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, review.getBooking_id());
	        ps.setInt(2, review.getService_id());
	        ps.setInt(3, review.getStaff_id());
	        ps.setInt(4, review.getId());
	        ps.setInt(5, review.getRating());  // ✅ ADD THIS
	        ps.setString(6, review.getComment());

	        return ps.executeUpdate() > 0;
	    }

	    
	 // Inside UserDao.java
	    public int getIdByUsername(String username) throws ClassNotFoundException, SQLException {
	        int id = -1;

	        String sql = "SELECT id FROM booking_tbl WHERE username = ?";
	        Connection conn = getConnection(); // Make sure this method gives a valid DB connection
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, username);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            id = rs.getInt("id");
	        }

	        rs.close();
	        ps.close();
	        conn.close();

	        return id;
	    }
	    
	    public Addbooking getBookingById(int booking_id) throws ClassNotFoundException, SQLException {
	        Addbooking booking = null;
	        String sql = "SELECT * FROM bookings WHERE booking_id = ?";

	        Connection conn = getConnection(); // Assuming this method exists in your DAO
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, booking_id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            booking = new Addbooking();
	            booking.setBid(rs.getInt("booking_id"));
	            booking.setUsername(rs.getString("username"));
	            booking.setDate(rs.getString("date"));
	            booking.setTime(rs.getString("time"));
	            booking.setService_id(rs.getInt("service_id"));
	            booking.setStaff_id(rs.getInt("staff_id"));
	            booking.setStatus(rs.getString("status"));
	            // Add more setters if your model has more fields
	        }

	        rs.close();
	        ps.close();
	        conn.close();

	        return booking;
	    }
	    public boolean hasUserReviewed(int booking_id, int id) throws SQLException, ClassNotFoundException {
	        String sql = "SELECT * FROM reviews WHERE booking_id = ? AND id = ?";
	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, booking_id);
	        ps.setInt(2, id);
	        ResultSet rs = ps.executeQuery();
	        boolean exists = rs.next();

	        rs.close();
	        ps.close();
	        conn.close();

	        return exists;
	    }
	    
	    public Map<Integer, ReviewSummary> getReviewSummaryForAllServices() throws SQLException, ClassNotFoundException{
	        String avgSql = "SELECT service_id, AVG(rating) AS avg_rating FROM reviews GROUP BY service_id";
	        String reviewSql = "SELECT * FROM reviews WHERE service_id = ?";

	        Connection conn = getConnection();

	        // Get average ratings per service
	        Statement stmt = conn.createStatement();
	        ResultSet rsAvg = stmt.executeQuery(avgSql);

	        Map<Integer, ReviewSummary> map = new HashMap<>();
	        while (rsAvg.next()) {
	            int serviceId = rsAvg.getInt("service_id");
	            double avgRating = rsAvg.getDouble("avg_rating");
	            map.put(serviceId, new ReviewSummary(avgRating, new ArrayList<>()));
	        }
	        rsAvg.close();

	        // For each service, get the reviews
	        PreparedStatement ps = conn.prepareStatement(reviewSql);
	        for (Integer serviceId : map.keySet()) {
	            ps.setInt(1, serviceId);
	            ResultSet rsReviews = ps.executeQuery();
	            List<Review> reviews = new ArrayList<>();
	            while (rsReviews.next()) {
	                Review r = new Review();
	                r.setId(rsReviews.getInt("id"));
	                r.setBooking_id(rsReviews.getInt("booking_id"));
	                r.setService_id(rsReviews.getInt("service_id"));
	                r.setStaff_id(rsReviews.getInt("staff_id"));
	                r.setRating(rsReviews.getInt("rating"));
	                r.setComment(rsReviews.getString("comment"));
	                reviews.add(r);
	            }
	            map.get(serviceId).setReviews(reviews);
	            rsReviews.close();
	        }
	        ps.close();
	        conn.close();

	        return map;
	    }

	    public List<Review> getReviewsByServiceId(int serviceId) throws SQLException, ClassNotFoundException {
	        List<Review> reviews = new ArrayList<>();
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/salondb", "root", "");


	        String sql = "SELECT * FROM reviews WHERE service_id = ?";
	        PreparedStatement stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, serviceId);
	        ResultSet rs = stmt.executeQuery();

	        while (rs.next()) {
	            Review review = new Review(
	                rs.getInt("booking_id"),
	                rs.getInt("service_id"),
	                rs.getInt("staff_id"),
	                rs.getInt("id"),
	                rs.getInt("rating"),
	                rs.getInt("rid"),
	                rs.getString("comment")
	            );
	            reviews.add(review);
	        }

	        conn.close();
	        return reviews;
	    }
	    public boolean deleteReview(int rid) throws SQLException, ClassNotFoundException {
	        String sql = "DELETE FROM reviews WHERE rid = ?";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, rid);
	            return ps.executeUpdate() > 0;
	        }
	    }
	    public List<Review> getAllReviews() throws SQLException, ClassNotFoundException {
	        List<Review> reviews = new ArrayList<>();
	        String sql = "SELECT r.rid, r.comment, u.username FROM reviews r LEFT JOIN booking_tbl u ON r.id = u.id";
	        try (Connection conn = getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql);
	             ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Review review = new Review();
	                review.setRid(rs.getInt("rid"));       // use "rid" here
	                review.setComment(rs.getString("comment"));
	                review.setUsername(rs.getString("username"));  // ensure Review class has username property
	                reviews.add(review);
	            }
	        }
	        return reviews;
	    }
	    public boolean deleteUserByUsername(String username) throws ClassNotFoundException, SQLException {
	        Connection conn = getConnection();  // Use your own getConnection method
	        String sql = "DELETE FROM booking_tbl WHERE username = ?";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, username);
	        int rowsAffected = ps.executeUpdate();
	        ps.close();
	        conn.close();
	        return rowsAffected > 0;
	    }
	    public Staff getTopRatedStaffForService(int service_id) throws SQLException, ClassNotFoundException {
	        String sql = "SELECT s.* FROM staff s " +
	                     "JOIN review r ON s.staff_id = r.staff_id " +
	                     "WHERE r.service_id = ? " +
	                     "GROUP BY s.staff_id " +
	                     "ORDER BY AVG(r.rating) DESC LIMIT 1";

	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, service_id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            Staff staff = new Staff();
	            staff.setStaff_id(rs.getInt("staff_id"));
	            staff.setSname(rs.getString("staff_name"));
	            
	            return staff;
	        }
	        return null;
	    }
	    public List<String> getTopRatedServices(int limit) throws Exception {
	        List<String> recommended = new ArrayList<>();
	        String sql = "SELECT s.name " +
	                     "FROM reviews r JOIN services s ON r.service_id = s.sid " +
	                     "GROUP BY r.service_id ORDER BY AVG(r.rating) DESC LIMIT ?";
	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, limit);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            recommended.add(rs.getString("name"));
	        }
	        return recommended;
	    }

	    public List<String> getTopRatedStaff(int limit) throws Exception {
	        List<String> recommended = new ArrayList<>();
	        String sql = "SELECT st.name " +
	                     "FROM reviews r JOIN staff st ON r.staff_id = st.sid " +
	                     "GROUP BY r.staff_id ORDER BY AVG(r.rating) DESC LIMIT ?";
	        Connection conn = getConnection();
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setInt(1, limit);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            recommended.add(rs.getString("name"));
	        }
	        return recommended;
	    }









		
	
}
