<%@ page import="model.UserDao" %>
<%@ page contentType="text/html;charset=ISO-8859-1" language="java" %>
<%
    String idStr = request.getParameter("id");
    boolean deleted = false;
    if (idStr != null) {
        int id = Integer.parseInt(idStr);
        UserDao dao = new UserDao();
        deleted = dao.deleteCustomer(id);
    }
    if (deleted) {
        response.sendRedirect("managecustomer.jsp?msg=Customer+deleted+successfully");
    } else {
        out.println("<h3>Failed to delete customer or invalid id.</h3>");
        out.println("<a href='managecustomer.jsp'>Back to Manage Customers</a>");
    }
%>
