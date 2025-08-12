<%@page import="model.UserDao"%>
<%@page import="java.time.LocalDate"%>
<%@page import="java.time.LocalTime"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <title>Booking</title>
</head>
<body>
<%
    
    String name = request.getParameter("name");
    String service = request.getParameter("service");
    String dateStr = request.getParameter("date");
    String timeStr = request.getParameter("time");
    String staffIdStr = request.getParameter("staffId");
    int staffId = Integer.parseInt(staffIdStr);


    String uname = (String)session.getAttribute("uname");
    if (uname != null) {
        UserDao dao = new UserDao();
        try {
            LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_DATE);
            LocalTime time = LocalTime.parse(timeStr, DateTimeFormatter.ISO_TIME);

            boolean booked = dao.bookAppointmentWithScheduling(name, service, date, time, staffId);

            if (booked) {
%>
                <script>
                    alert("Your booking was successful!");
                    window.location = "ViewBooking.jsp";
                </script>
<%
            } else {
                // Optional: suggest a better slot here
%>
                <script>
                    alert("The selected time is unavailable. Please try a different time.");
                    window.location = "AddBookingForm.jsp";
                </script>
<%
            }
        } catch(Exception e) {
            e.printStackTrace();
%>
            <script>
                alert("Error processing your booking. Please check the input.");
                window.location = "AddBookingForm.jsp";
            </script>
<%
        }
    } else {
        // Not logged in: store form data and redirect to login
        session.setAttribute("username", username);
        session.setAttribute("name", name);
        session.setAttribute("service", service);
        session.setAttribute("date", dateStr);
        session.setAttribute("time", timeStr);
        response.sendRedirect("login.html");
    }
%>
</body>
</html>
