<%@ page import="java.util.*, model.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    UserDao dao = new UserDao();
    List<AddServices> services = dao.getAllServices();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Staff</title>
    <link rel="stylesheet" href="css/your-existing-style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Add New Staff</h2>
    <form action="<%= request.getContextPath() %>/StaffServlet" method="post">
        <input type="hidden" name="action" value="add"/>

        <div class="mb-3">
            <label for="sname" class="form-label">Staff Name</label>
            <input type="text" class="form-control" id="sname" name="sname" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Select Services</label>
            <div class="form-check">
                <% for (AddServices s : services) { %>
                    <div>
                        <input class="form-check-input" type="checkbox" name="services" value="<%= s.getSid() %>" id="service_<%= s.getSid() %>">

                        <label class="form-check-label" for="service_<%= s.getSid() %>"><%= s.getServiceName() %></label>
                    </div>
                <% } %>
            </div>
        </div>

        <button type="submit" class="btn btn-success">Add Staff</button>
        <a href="ManageStaff.jsp" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
