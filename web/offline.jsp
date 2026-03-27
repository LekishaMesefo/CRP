<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Server Offline</title>

    <meta name="theme-color" content="#004B87">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <!-- Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Poppins', sans-serif;
            background: #f4f6f9;
            color: #004B87;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            text-align: center;
        }

        .offline-container {
            background: #ffffff;
            padding: 40px;
            border-radius: 16px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
            max-width: 420px;
            width: 90%;
        }

        .offline-container img {
            width: 100px;
            margin-bottom: 20px;
        }

        h1 {
            font-size: 24px;
            font-weight: 700;
            margin-bottom: 10px;
        }

        p {
            font-size: 15px;
            line-height: 1.6;
            margin-bottom: 25px;
        }

        .status {
            display: inline-block;
            padding: 6px 14px;
            border-radius: 20px;
            background: #ffe6e6;
            color: #b30000;
            font-size: 13px;
            font-weight: 600;
            margin-bottom: 20px;
        }

        .retry-btn {
            display: inline-block;
            padding: 12px 22px;
            border-radius: 8px;
            background: #004B87;
            color: #ffffff;
            text-decoration: none;
            font-weight: 600;
            transition: background 0.3s ease;
        }

        .retry-btn:hover {
            background: #00335f;
        }

        footer {
            margin-top: 25px;
            font-size: 12px;
            color: #777;
        }
    </style>
</head>

<body>

    <div class="offline-container">
        <img src="icons/logo-192.png" alt="TUT Logo">

        <span class="status">Server Offline</span>

        <h1>Connection Unavailable</h1>

        <p>
            The TUT Computer Problem Reporting system is currently unavailable.<br>
            This may be due to a network issue or the server being temporarily offline.
        </p>

        <a href="index.jsp" class="retry-btn">Try Again</a>

        <footer>
            &copy; 2025 TUT Computer Problem Reporting
        </footer>
    </div>

</body>
</html>
