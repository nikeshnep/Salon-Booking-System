<%@ page import="java.util.*" %>
<%@ page import="model.*" %>
<%@ page session="true" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String bookingIdParam = request.getParameter("booking_id");
    if (bookingIdParam == null || bookingIdParam.isEmpty()) {
        out.println("<h3>Error: Missing booking ID in request.</h3>");
        return;
    }

    int booking_id = Integer.parseInt(bookingIdParam);
    UserDao dao = new UserDao();
    Addbooking booking = dao.getBookingById(booking_id);

    if (booking == null) {
        out.println("<h3>Error: No booking found with ID " + booking_id + "</h3>");
        return;
    }
%>


<!DOCTYPE html>
<html>
<head>
    <title>Submit Review</title>
    <link rel="stylesheet" href="css2/bootstrap.min.css">
</head>
<body class="container mt-5">
    <h2>Submit Review for Booking ID: <%= booking_id %></h2>
    <form action="SubmitReviewServlet" method="post">
        <input type="hidden" name="booking_id" value="<%= booking_id %>">
        <input type="hidden" name="service_id" value="<%= booking.getService_id() %>">
        <input type="hidden" name="staff_id" value="<%= booking.getStaff_id() %>">
        
        <div class="mb-3">
            <label for="rating" class="form-label">Rating (1 to 5):</label>
            <input type="number" name="rating" class="form-control" min="1" max="5" required>
        </div>

        <div class="mb-3">
            <label for="comment" class="form-label">Comment:</label>
            <textarea name="comment" class="form-control" rows="4"></textarea>
        </div>

        <button type="submit" class="btn btn-primary">Submit Review</button>
    </form>
</body>
</html>
