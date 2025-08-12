<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*" %>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<%@ page import="model.UserDao" %>
<%@ page import="model.Addbooking" %>
<%@ page session="true" %>
<%
    String uname = (String) session.getAttribute("username");
    if (uname == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<%
    int userId = (session.getAttribute("userId") != null) ? Integer.parseInt(session.getAttribute("userId").toString()) : -1;
    double totalBookingPrice = 0;

    if (userId != -1) {
        try {
            UserDao dao = new UserDao();
            totalBookingPrice = dao.getTotalBookingPriceByUser(userId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
%>


<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>User Dashboard</title>
    <meta content="width=device-width, initial-scale=1.0" name="viewport">

    <!-- Google Web Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Open+Sans:wght@400;600&family=Roboto:wght@500;700&display=swap" rel="stylesheet"> 

    <!-- Bootstrap & Icons -->
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">

    <!-- Custom CSS -->
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>
    <!-- Sidebar + Header Layout -->
    <div class="container-fluid">
        <div class="row flex-nowrap">
            <!-- Sidebar -->
            <div class="col-auto col-md-3 col-xl-2 px-sm-2 bg-secondary d-flex flex-column justify-content-between min-vh-100">
                <div>
                    <h4 class="text-white text-center py-3">Welcome, <%= uname %></h4>
                    <ul class="nav nav-pills flex-column mb-sm-auto mb-0 align-items-sm-start" id="menu">
                        <li><a href="UserDashboard.jsp" class="nav-link text-white"> <i class="bi bi-speedometer2"></i> Dashboard</a></li>
                        <li><a href="ViewBooking.jsp" class="nav-link text-white"> <i class="bi bi-calendar-check"></i> View Bookings</a></li>
                        <li><a href="AddBookingForm.jsp" class="nav-link text-white"> <i class="bi bi-plus-circle"></i> Book Appointment</a></li>
                        <li><a href="DeleteAccount.jsp" class="nav-link text-white"> <i class="bi bi-trash"></i> Delete Account</a></li>
                        <li><a href="logout.jsp" class="nav-link text-white"> <i class="bi bi-box-arrow-right"></i> Logout</a></li>
                    </ul>
                </div>
            </div>

            <!-- Main Content -->
            <div class="col py-3">
                <div class="container bg-light rounded shadow-sm p-4">
                    <h3 class="mb-4">Dashboard Overview</h3>

                    <div class="row g-4">
                        <!-- Card: Appointments -->
                        <div class="col-sm-6 col-xl-4">
                            <div class="bg-primary text-white rounded p-3 text-center">
                                <h4><i class="bi bi-calendar3"></i></h4>
                                <p class="mb-0">View Your Appointments</p>
                                <a href="ViewBooking.jsp" class="btn btn-light btn-sm mt-2">Go</a>
                            </div>
                        </div>

                        <!-- Card: New Booking -->
                        <div class="col-sm-6 col-xl-4">
                            <div class="bg-success text-white rounded p-3 text-center">
                                <h4><i class="bi bi-plus-square"></i></h4>
                                <p class="mb-0">Book a New Appointment</p>
                                <a href="AddBookingForm.jsp" class="btn btn-light btn-sm mt-2">Go</a>
                            </div>
                        </div>

                        <!-- Card: Delete Account -->
                        <div class="col-sm-6 col-xl-4">
                            <div class="bg-danger text-white rounded p-3 text-center">
                                <h4><i class="bi bi-person-dash"></i></h4>
                                <p class="mb-0">Delete Your Account</p>
                                <a href="DeleteAccount.jsp" class="btn btn-light btn-sm mt-2">Go</a>
                            </div>
                        </div>
                        <div class="col-sm-6 col-xl-4">
    <div class="bg-info text-white rounded p-3 text-center">
        <h4><i class="bi bi-currency-rupee"></i></h4>
        <p class="mb-1">Total Booking Amount</p>
        <h5>Rs.<%= String.format("%.2f", totalBookingPrice) %></h5>
    </div>
</div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="js2/bootstrap.bundle.min.js"></script>
</body>
</html>
