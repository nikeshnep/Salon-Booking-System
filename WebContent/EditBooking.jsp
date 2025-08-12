<%@ page import="java.sql.*" %>
<%
    int bid = Integer.parseInt(request.getParameter("bid"));
    Connection con = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    try {
        Class.forName("com.mysql.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/salon", "root", "");
        pst = con.prepareStatement("SELECT * FROM bookings WHERE bid = ?");
        pst.setInt(1, bid);
        rs = pst.executeQuery();
        if (rs.next()) {
%>
<html>
<head>
    <title>Edit Booking</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Edit Booking</h2>
    <form action="UpdateBookingServlet" method="post">
        <input type="hidden" name="bid" value="<%= bid %>">
        <div class="form-group">
            <label>User ID:</label>
            <input type="text" name="id" class="form-control" value="<%= rs.getInt("id") %>" required>
        </div>
        <div class="form-group">
            <label>Service ID:</label>
            <input type="text" name="sid" class="form-control" value="<%= rs.getInt("sid") %>" required>
        </div>
        <div class="form-group">
            <label>Staff ID:</label>
            <input type="text" name="staff_id" class="form-control" value="<%= rs.getInt("staff_id") %>" required>
        </div>
        <div class="form-group">
            <label>Booking Date:</label>
            <input type="date" name="booking_date" class="form-control" value="<%= rs.getString("booking_date") %>" required>
        </div>
        <div class="form-group">
            <label>Booking Time:</label>
            <input type="time" name="booking_time" class="form-control" value="<%= rs.getString("booking_time") %>" required>
        </div>
        <button type="submit" class="btn btn-success">Update Booking</button>
    </form>
</div>
</body>
</html>
<%
    }
    } catch (Exception e) {
        out.println("Error: " + e.getMessage());
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (pst != null) pst.close(); } catch (Exception e) {}
        try { if (con != null) con.close(); } catch (Exception e) {}
    }
%>
