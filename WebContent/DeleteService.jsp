<%@page import="model.UserDao"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
    try {
        int id = Integer.parseInt(request.getParameter("id"));
        UserDao dao = new UserDao();
        int result = dao.deleteServiceById(id);
        if(result > 0){
%>
            <script>
                alert("Service deleted successfully");
                window.location = "ManageService.jsp";
            </script>
<%
        } else {
%>
            <script>
                alert("Failed to delete service");
                window.location = "ManageService.jsp";
            </script>
<%
        }
    } catch(Exception e) {
        e.printStackTrace();
    }
%>