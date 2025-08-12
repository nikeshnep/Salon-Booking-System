<%@ page import="java.util.List" %>
<%@ page import="model.UserDao" %>
<%@ page import="model.AddServices" %>

<%
    UserDao dao = new UserDao();
    List<AddServices> services = dao.getAllServices();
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
    <title>Manage Services</title>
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
    <h3 class="mb-4">Manage Services</h3>
    <a href="AddServices.jsp" class="btn btn-primary mb-3"><i class="bi bi-plus-lg"></i> Add New Service</a>

    <div class="table-responsive bg-light rounded p-3 shadow-sm">
        <table class="table table-bordered table-hover text-start align-middle">
            <thead class="table-primary">
                <tr>
                    <th>ID</th>
                    <th>Service Name</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% for (AddServices s : services) { %>
                <tr>
                    <td><%= s.getSid() %></td>
                    <td><%= s.getServiceName() %></td>
                    <td>Rs.<%= s.getServicePrice() %></td>
                    <td>
                        <a href="EditService.jsp?id=<%= s.getSid() %>" class="btn btn-sm btn-warning">Edit</a>
                        <a href="DeleteService.jsp?id=<%= s.getSid() %>" class="btn btn-sm btn-danger">Delete</a>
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
