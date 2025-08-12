<%@ page import="java.util.List" %>
<%@ page import="model.Staff" %>
<%@ page import="model.UserDao" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    UserDao dao = new UserDao();
    List<Staff> staffList = dao.getAllStaff();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Manage Staff</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <!-- Bootstrap CSS -->
    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Custom CSS -->
    <link href="css2/style.css" rel="stylesheet">

    <style>
        table.table tbody tr td {
            color: #000000; /* Ensures black text */
        }
    </style>
</head>
<body>

<div class="container-fluid pt-4 px-4">
    <h3 class="mb-4">Manage Staff</h3>
    <a href="AddStaff.jsp" class="btn btn-primary mb-3"><i class="bi bi-plus-lg"></i> Add New Staff</a>

    <div class="table-responsive bg-light rounded p-3 shadow-sm">
        <table class="table table-bordered table-hover text-start align-middle">
            <thead class="table-primary">
                <tr>
                    <th>Staff ID</th>
                    <th>Name</th>
                    <th>Specializations</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% for (Staff staff : staffList) { %>
                <tr>
                    <td><%= staff.getStaff_id() %></td>
                    <td><%= staff.getSname() %></td>
                    <td><%= staff.getSpecializationDisplay() != null && !staff.getSpecializationDisplay().isEmpty() ? staff.getSpecializationDisplay() : "None" %></td>


                    <td>
                        <a href="EditStaff.jsp?staff_id=<%= staff.getStaff_id() %>" class="btn btn-sm btn-warning">Edit</a>
                        <a href="StaffServlet?action=delete&staff_id=<%= staff.getStaff_id() %>" 
                           class="btn btn-sm btn-danger"
                           onclick="return confirm('Are you sure you want to delete this staff member?');">Delete</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="js2/bootstrap.bundle.min.js"></script>
</body>
</html>
