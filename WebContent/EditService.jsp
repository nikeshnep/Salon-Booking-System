<!-- EditService.jsp -->
<%@page import="model.UserDao"%>
<%@page import="model.AddServices"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
    String id = request.getParameter("id");
    AddServices service = new UserDao().getServiceById(Integer.parseInt(id));
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Edit Service</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
            padding: 20px;
        }
        .container {
            width: 40%;
            margin: auto;
            background-color: #fff;
            padding: 20px;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }
        input, button {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            background-color: #ff2e46;
            color: white;
            font-weight: bold;
        }
        button:hover {
            background-color: #6d44b8;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Edit Service</h2>
        <form action="UpdateService.jsp" method="post">
            <input type="hidden" name="sid" value="<%= service.getSid() %>" />
            <input type="text" name="name" value="<%= service.getServiceName() %>" required />

            <input type="text" name="price" value="<%= service.getServicePrice() %>" required />
            <button type="submit">Update Service</button>
        </form>
    </div>
</body>
</html>

<!-- DeleteService.jsp -->

