<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
            background: #f8f9fa;
            color: #004B87;
            text-align: center;
        }

        .header {
            background: #e6f0f7;
            padding: 20px;
        }

        .header h1 {
            margin: 0;
            font-size: 28px;
            font-weight: 700;
            color: #004B87;
        }

        .container {
            margin-top: 50px;
        }

        .welcome-box {
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            display: inline-block;
        }

        .welcome-box h2 {
            margin-top: 0;
            color: #004B87;
        }

        .button-group {
            margin-top: 20px;
        }

        .btn {
            display: inline-block;
            text-decoration: none;
            padding: 12px 20px;
            margin: 10px;
            border-radius: 8px;
            background-color: #004B87;
            color: white;
            font-weight: 600;
            transition: background-color 0.3s ease;
        }

        .btn:hover {
            background-color: #00335f;
        }

        .footer {
            margin-top: 50px;
            padding: 15px;
            background: #e6f0f7;
            color: #004B87;
        }
    </style>
</head>
<body>
    <img src="1.jpeg" alt="logo"/>
    <div class="header">
        <h1>TUT Computer Problem Reporting</h1>
    </div>

    <div class="container home-page">
        <div class="welcome-box">
            <h2>Welcome!</h2>
            <p>Please select an option below to continue:</p>
            <div class="button-group">
                <a href="Report_Problem.jsp" class="btn">Student Reporting a Computer</a>
                <a href="AdminLogin.jsp" class="btn">IT Technician</a>
            </div>
        </div>
    </div>

    <div class="footer">
        &copy; 2025 TUT Computer Problem Reporting
    </div>
</body>
</html>
