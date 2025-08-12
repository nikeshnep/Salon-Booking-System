<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="model.UserDao"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Delete Account - User Dashboard</title>
    <meta content="width=device-width, initial-scale=1.0" name="viewport">

    <link href="css2/bootstrap.min.css" rel="stylesheet">
    <link href="css2/style.css" rel="stylesheet">
</head>
<body>

<div class="container-fluid pt-4 px-4">
    <div class="bg-secondary rounded p-4 col-md-6 mx-auto">
        <h3 class="text-center text-danger mb-4">Delete Account</h3>
        <form action="DeleteAccountServlet" method="post" onsubmit="return confirm('Are you sure you want to delete your account? This action cannot be undone.')">
            <div class="mb-3">
                <label class="form-label text-white">Username</label>
                <input type="text" class="form-control" name="username" required>
            </div>
            <div class="mb-3">
                <label class="form-label text-white">Password</label>
                <input type="password" class="form-control" name="password" required>
            </div>
            <button type="submit" class="btn btn-danger w-50 d-block mx-auto">Delete Account</button>
        </form>
    </div>
</div>

</body>
</html>
