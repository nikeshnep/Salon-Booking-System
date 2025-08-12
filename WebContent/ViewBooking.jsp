<%@page import="java.util.List"%>
<%@page import="model.Addbooking"%>
<%@page import="model.UserDao"%>
<%@page import="model.Review"%>
<%@page import="java.util.*"%>
<%@page import="java.time.*" %>
<%@page import="java.time.format.DateTimeFormatter" %>
<%@page import="java.text.*" %>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>


<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>View Booking</title>
    <!-- [stylesheets skipped for brevity] -->
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>

<div class="container-fluid pt-4 px-4">
    <div class="bg-secondary text-center rounded p-4">
        <div class="d-flex align-items-center justify-content-between mb-4">
            <h6 class="mb-0">All Bookings</h6>
            <a class="btn btn-sm btn-primary" href="AddBookingForm.jsp">ADD Booking</a>
        </div>

        <div class="table-responsive">
            <table class="table text-start align-middle table-bordered table-hover mb-0">
                <thead>
                    <tr class="text-white">
                        <th>ID</th>
                        <th>Name</th>                       
                        <th>Service</th>
                        <th>Staff</th>
                        <th>Date</th>
                        <th>Time</th>
                        <th>Price(Rs)</th>                                          
                        <th>Review</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    UserDao db = new UserDao();
    		

                    String username = (String) session.getAttribute("username");
    		int id = db.getIdByUsername(username);
                    List<Addbooking> ul = db.viewUserBooking(username);
                    for (Addbooking u : ul) {
                %>
                    <tr>
                        <td><%= u.getBid() %></td>
                        <td><%= u.getName() %></td>                        
                        <td><%= u.getService() %></td>
                        <td><%= u.getStaff() %></td>
                        <td><%= u.getDate() %></td>
                        <td><%= u.getTime() %></td>
                        <td><%= u.getPrice() %></td>
                        
                        
                        <td>
    <%
        // Get booking date and time from Addbooking
        String dateStr = u.getDate();  // e.g., "2025-07-30"
        String timeStr = u.getTime();  // e.g., "14:00"

        // Parse to LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime bookingDateTime = LocalDateTime.parse(dateStr + " " + timeStr, formatter);

        // Get current time
        LocalDateTime now = LocalDateTime.now();

        boolean alreadyReviewed = db.hasUserReviewed(u.getBid(), id);

        if (now.isAfter(bookingDateTime)) {
            if (!alreadyReviewed) {
    %>
                <a class="btn btn-sm btn-warning" href="SubmitReview.jsp?booking_id=<%= u.getBid() %>">Review</a>
    <%
            } else {
    %>
                <button class="btn btn-sm btn-success" disabled>Reviewed</button>
    <%
            }
        } else {
    %>
            <button class="btn btn-sm btn-secondary" disabled>Not Yet</button>
    <%
        }
    %>
</td>
<td>
<%
    if (now.isBefore(bookingDateTime)) {
%>
    <form action="CancelBookingServlet" method="post" onsubmit="return confirm('Are you sure you want to cancel this booking?');">
        <input type="hidden" name="booking_id" value="<%= u.getBid() %>">
        <button type="submit" class="btn btn-sm btn-danger">Cancel</button>
    </form>
<%
    } else {
%>
    <button class="btn btn-sm btn-secondary" disabled>Past</button>
<%
    }
%>
</td>



                        
                        
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
