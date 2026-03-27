<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Take Over Task</title>
    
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
        input[type="text"] {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 6px;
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
        button:disabled {
            background-color: gray;
            cursor: not-allowed;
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
        .success-box {
            margin-top: 20px;
            padding: 15px;
            border-radius: 5px;
            background-color: #e7f5ff;
            border: 1px solid #004B87;
        }
        .error-box {
            margin-top: 20px;
            padding: 15px;
            border-radius: 5px;
            background-color: #ffe7e7;
            border: 1px solid #ff4d4d; 
        }
    </style>
</head>
<body>
    <div class="container">

        <img src="1.jpeg" alt="logo">

        <h2>Take Over Problem Task</h2>

        <% 
           String id = request.getParameter("id");
           if (request.getAttribute("id") != null) {
               id = String.valueOf(request.getAttribute("id"));
           }

           String currentReportedTo = (String) request.getAttribute("currentTechnician");
           String currentStatus = (String) request.getAttribute("currentStatus");
        %>

        <p><b>Task ID:</b> <%= id != null ? id : "N/A" %></p>
        <p><b>Currently Assigned To:</b> 
            <%= currentReportedTo != null ? currentReportedTo : "N/A" %>
        </p>
        <p><b>Status:</b> 
            <%= currentStatus != null ? currentStatus : "Not started" %>
        </p>

        <% if (id != null) { %>
       
        <form action="${pageContext.request.contextPath}/TakeOverTask" method="POST">
            <input type="hidden" name="id" value="<%= id %>">

            <label for="reported_to">Your Name:</label>
     
            <input type="text" id="reported_to" name="reported_to"
                   value="${param.reported_to}" required>

            <% if ("Taken".equalsIgnoreCase(currentStatus)) { %>
                
                <button disabled>Already Taken</button>
            <% } else { %>
                <button type="submit">Confirm Take Over</button>
            <% } %>
        </form>

        <% } else { %>
            <div class="error-box">❌ Invalid Task ID.</div>
        <% } %>

        <a href="${pageContext.request.contextPath}/index.jsp" class="btn">
            Go back to home page
        </a>

        <% String successMessage = (String) request.getAttribute("successMessage");
           if (successMessage != null) { %>
            <div class="success-box">✅ <%= successMessage %></div>
        <% } %>

        <% String errorMessage = (String) request.getAttribute("errorMessage");
           if (errorMessage != null) { %>
            <div class="error-box">❌ <%= errorMessage %></div>
        <% } %>

    </div>
</body>
</html>