<%@ page import="model.UserDao" %>
<%@ page import="model.Staff" %>
<%@ page import="model.AddServices" %>
<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String staffIdStr = request.getParameter("staff_id");
    int staffId = Integer.parseInt(staffIdStr);
    UserDao dao = new UserDao();
    Staff staff = dao.getStaffById(staffId);
    List<AddServices> allServices = dao.getAllServices();
    List<Integer> staffServiceIds = dao.getServiceIdsByStaffId(staffId); // You need to implement this in UserDao
%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Staff</title>
    <link rel="stylesheet" href="css/your-existing-style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Edit Staff</h2>
    <form action="StaffServlet" method="post">
        <input type="hidden" name="action" value="edit"/>
        <input type="hidden" name="staff_id" value="<%= staff.getStaff_id() %>"/>

        <div class="mb-3">
            <label for="sname" class="form-label">Staff Name</label>
            <input type="text" class="form-control" id="sname" name="sname" value="<%= staff.getSname() %>" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Specialization (Select Services)</label>
            <div class="form-check">
                <% for (AddServices s : allServices) { %>
                    <div>
                        <input class="form-check-input" type="checkbox" name="services" value="<%= s.getSid() %>" id="service_<%= s.getSid() %>"
                            <%= staffServiceIds.contains(s.getSid()) ? "checked" : "" %>>
                        <label class="form-check-label" for="service_<%= s.getSid() %>"><%= s.getServiceName() %></label>
                    </div>
                <% } %>
            </div>
        </div>

        <button type="submit" class="btn btn-primary">Update Staff</button>
        <a href="ManageStaff.jsp" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
