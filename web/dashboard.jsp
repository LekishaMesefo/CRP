<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <div class="header">
        <h1>TUT COMPUTER RELATED PROBLEMS</h1>
    </div>

    <div class="container dashboard">
        <div class="dashboard-card">
            <h2>Welcome, ${full_name}!</h2>
            <p>PLEASE REPORT YOUR PROBLEM OR CHECK STATUS OF PREVIOUS REPORT</p>
            <a href="LogoutServlet" class="btn logout">Logout</a>
        </div>
    </div>

    <div class="footer">
        &copy; 2025 TUT GA-RANKUWA 0208
    </div>
</body>
</html>
