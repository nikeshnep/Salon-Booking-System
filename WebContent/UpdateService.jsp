<%@ page import="model.UserDao" %>
<%@ page import="java.sql.*" %>
<%@ page import="java.io.*" %>

<%
try {
    int sid = Integer.parseInt(request.getParameter("sid"));
    String name = request.getParameter("name");
    String price = request.getParameter("price");

    UserDao dao = new UserDao();
    int result = dao.updateService(sid, name, price);

    if (result > 0) {
%>
        <script>
            alert("Service updated successfully!");
            window.location.href = "ManageService.jsp";
        </script>
<%
    } else {
%>
        <script>
            alert("Failed to update service. No rows affected.");
            window.location.href = "EditService.jsp?sid=<%= sid %>";
        </script>
<%
    }
} catch (Exception e) {
    out.println("<h3 style='color:red;'>An error occurred while updating service: " + e.getMessage() + "</h3>");
    e.printStackTrace(new PrintWriter(out));
}
%>
