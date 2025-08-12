<%@ page import="java.util.List" %>
<%@ page import="model.UserDao" %>
<%@ page import="model.Customer" %>

<%
    UserDao dao = new UserDao();
    List<Customer> customers = dao.getAllCustomers();
%>

<!DOCTYPE html>
<html>
<head>
<style>
  table.table tbody tr td {
      color: #000000;
  }
</style>
    <meta charset="utf-8">
    <title>Manage Customers</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <!-- Bootstrap CSS -->
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Your existing custom CSS -->
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>

<div class="container-fluid pt-4 px-4">
    <h3 class="mb-4">Manage Customers</h3>
    

    <div class="table-responsive bg-light rounded p-3 shadow-sm">
        <table class="table table-bordered table-hover text-start align-middle">
            <thead class="table-primary">
                <tr>
                    <th>Customer ID</th>
                    <th>Username</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% for (Customer cust : customers) { %>
                <tr>
                    <td><%= cust.getId() %></td>
                    <td><%= cust.getUsername() %></td>
                    <td><%= cust.getFullName() %></td>
                    <td><%= cust.getEmail() %></td>
                    <td><%= cust.getPhone() %></td>
                    <td>
                        <a href="EditCustomer.jsp?id=<%= cust.getId() %>" class="btn btn-sm btn-warning">Edit</a>
                        <a href="DeleteCustomer.jsp?id=<%= cust.getId() %>" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure you want to delete this customer?');">Delete</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<!-- Bootstrap JS Bundle -->
<script src="js2/bootstrap.bundle.min.js"></script>
</body>
</html>
