<%@ page import="java.util.List" %>
<%@ page import="model.Review" %>
<%@ page import="model.UserDao" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>

<%
    // Check if admin is logged in
    
    String role = (session != null) ? (String) session.getAttribute("role") : null;
    if (role == null || !role.equalsIgnoreCase("admin")) {
        response.sendRedirect("login.jsp?error=Please login as admin");
        return;
    }

    UserDao dao = new UserDao();
    List<Review> reviews = null;
    try {
        reviews = dao.getAllReviews(); // You'll need to create this method to get all reviews with usernames
    } catch (Exception e) {
        e.printStackTrace();
    }

    String msg = request.getParameter("msg");
    String error = request.getParameter("error");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Admin - Manage Reviews</title>
    <link href="css2/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="container mt-4">
    <h2>All User Reviews</h2>

    

    <table class="table table-bordered table-hover">
        <thead class="table-dark">
    <tr>
        <th>Review ID</th>
        <th>User Name</th>
        <th>Comment</th>
        <th>Action</th>
    </tr>
</thead>

        <tbody>
<% if (reviews != null && !reviews.isEmpty()) {
    for (Review r : reviews) { %>
    <tr>
        <td><%= r.getRid() %></td>
        <td><%= r.getUsername() != null ? r.getUsername() : "N/A" %></td>
        <td><%= r.getComment() != null ? r.getComment() : "" %></td>
        <td>
            <a href="DeleteReviewServlet?rid=<%= r.getRid() %>" 
               onclick="return confirm('Are you sure you want to delete this comment?');"
               class="btn btn-danger btn-sm">
                Delete
            </a>
        </td>
    </tr>
<%  }
} else { %>
    <tr>
        <td colspan="4" class="text-center">No comments found.</td>
    </tr>
<% } %>
</tbody>

    </table>

    <a href="adminDashboard.jsp" class="btn btn-secondary">Back to Admin Dashboard</a>
</body>
</html>
