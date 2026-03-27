<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Report a Computer Problem</title>
    
    <link rel="stylesheet" href="tut.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f9ff;
            margin: 0;
            padding: 0;
        }

        .container {
            max-width: 600px;
            margin: 50px auto;
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            text-align: center;
        }

        img {
            display: block;
            margin: 0 auto 20px;
            width: 120px;
            height: auto;
        }

        h2 {
            color: #004B87;
        }

        label {
            display: block;
            text-align: left;
            font-weight: bold;
            margin-top: 15px;
            color: #002D62;
        }

        input[type="text"],
        input[type="email"],
        textarea {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
            resize: none;
            font-size: 14px;
        }
        button {
            margin-top: 20px;
            padding: 10px 20px;
            background-color: #004B87;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 15px;
            transition: background-color 0.3s ease;
        }

        button:hover {
            background-color: #00345f;
        }

        .btn {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            background-color: #004B87;
            color: white;
            padding: 10px 20px;
            border-radius: 6px;
            transition: background-color 0.3s ease;
        }

        .btn:hover {
            background-color: #00345f;
        }

        .success-box, .error-box {
            margin-top: 20px;
            padding: 15px;
            border-radius: 5px;
            border: 1px solid #004B87;
            text-align: center;
        }

        .success-box {
            background-color: #e7f5ff;
        }

        .error-box {
            background-color: #ffe7e7;
            border-color: red;
            color: red;
        }
    </style>
</head>
<body>
    <div class="container">
        <img src="1.jpeg" alt="logo">

        <h2>Report a Computer Problem</h2>

        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) { 
        %>
            <div class="error-box">
                <strong>⚠ Error:</strong> <%= error %>
            </div>
        <% } %>

        <form action="ReportProblem" method="POST">
            <label for="problem_description">Problem Description:</label>
            <textarea id="problem_description" name="problem_description" rows="3" required></textarea>

            <label for="venue">Venue (e.g., Lab name or room):</label>
            <input type="text" id="venue" name="venue" required>

            <label for="reporter_name">Your Name:</label>
            <input type="text" id="reporter_name" name="reporter_name" required>

            <label for="reporter_email">Your Email:</label>
            <input type="email" id="reporter_email" name="reporter_email" required>

            <button type="submit">Submit</button>
        </form>

        <a href="Check_Problem.jsp" class="btn">Check the problem you reported</a>
        <a href="index.jsp" class="btn">Go back to home page</a>

        <% 
            // Display success message if problem was submitted
            Integer generatedId = (Integer) request.getAttribute("generatedId");
            if (generatedId != null) {
        %>
            <div class="success-box">
                <strong>✅ Problem submitted successfully!</strong><br>
                Your unique problem ID is: 
                <span style="color:#004B87; font-weight:bold;"><%= generatedId %></span><br>
                Use this ID later to check your problem’s status.  
            </div>
        <% 
            } 
        %>
    </div>
</body>
</html>
