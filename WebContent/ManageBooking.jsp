<%@ page import="java.util.List" %>
<%@ page import="model.UserDao" %>
<%@ page import="model.Addbooking" %>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Manage Bookings</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    
    <!-- Bootstrap & Icons -->
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Custom CSS -->
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>

<div class="container-fluid pt-4 px-4">
    <h3 class="mb-4">Manage Bookings</h3>
    <div class="table-responsive bg-light rounded p-3 shadow-sm">
        <table class="table table-bordered table-hover text-start align-middle" style="color: black;">
            <thead class="table-primary">
                <tr>
                    <th>Booking ID</th>
                    <th>Name</th>
                    <th>Service</th>
                    <th>Staff</th>
                    <th>Date</th>
                    <th>Time</th>
                    <th>Price</th>                    
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    UserDao dao = new UserDao();
                    List<Addbooking> bookings = dao.viewAllBooking();  // You need this method in UserDao

                    for(Addbooking b : bookings) {
                %>
                <tr>
                    <td><%= b.getBid() %></td>
                    <td><%= b.getName() %></td>
                    <td><%= b.getService() %></td>
                    <td><%= b.getStaff() %></td>
                    <td><%= b.getDate() %></td>
                    <td><%= b.getTime() %></td>
                    <td><%= b.getPrice() %></td>                    
                    <td>
                        
                        <a href="DeleteBooking.jsp?bid=<%= b.getBid() %>" class="btn btn-sm btn-danger" 
                           onclick="return confirm('Are you sure you want to delete this booking?');">Delete</a>
                    </td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>
</div>

<script src="js2/bootstrap.bundle.min.js"></script>
</body>
</html>
