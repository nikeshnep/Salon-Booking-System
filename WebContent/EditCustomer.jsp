<%@ page import="model.UserDao, model.Customer" %>
<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=ISO-8859-1" language="java" %>
<%
    String idStr = request.getParameter("id");
    Customer customer = null;
    if (idStr != null) {
        int id = Integer.parseInt(idStr);
        UserDao dao = new UserDao();
        customer = dao.getCustomerById(id);
    }
    if (customer == null) {
        out.println("<h3>Customer not found!</h3>");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Edit Customer</title>
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h3>Edit Customer</h3>
    <form action="UpdateCustomerServlet" method="post" class="p-3 bg-light rounded shadow-sm">
        <input type="hidden" name="id" value="<%=customer.getId()%>" />
        
        <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" name="username" id="username" class="form-control" value="<%=customer.getUsername()%>" required>
        </div>
        
        <div class="mb-3">
            <label for="fullname" class="form-label">Full Name</label>
            <input type="text" name="fullname" id="fullname" class="form-control" value="<%=customer.getFullName()%>" required>
        </div>
        
        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <input type="email" name="email" id="email" class="form-control" value="<%=customer.getEmail()%>" required>
        </div>
        
        <div class="mb-3">
            <label for="phone" class="form-label">Phone</label>
            <input type="text" name="phone" id="phone" class="form-control" value="<%=customer.getPhone()%>" required>
        </div>
        
        <button type="submit" class="btn btn-primary">Update Customer</button>
        <a href="managecustomer.jsp" class="btn btn-secondary">Cancel</a>
    </form>
</div>
<script src="js2/bootstrap.bundle.min.js"></script>
</body>
</html>
