<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Check Reported Problem Progress</title>
    <link rel="stylesheet" href="check.css">
        <style> 
        .result-text {
            color: #004B87;
            font-weight: 600;
            margin-top: 10px;
        }
        .container {
            text-align: center;
        }
        img {
            width: 120px;
            display: block;
            margin: 0 auto 20px auto;
        }
        button {
            background-color: #004B87;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
        }
        button:hover {
            background-color: #00345e;
            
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
            background-color: #00345f; /* same darker blue on hover */
        }
        
    </style>

</head>
<body>
    <div class="container">
        <img src="1.jpeg" alt="logo"/>
        <h2>Check a Computer Problem Progress</h2>

        <form action="CheckProblem" method="POST">
            <label for="id">Please provide the given ID:</label>
            <input type="text" id="id" name="id" required>

            <label for="reporter_name">Please provide the reporter name:</label>
            <input type="text" id="reporter_name" name="reporter_name" required>
            
            <button type="submit">Submit</button>
            <a href="index.jsp" class="btn">Go back to home page</a>
        </form>

        <%
            String status = (String) request.getAttribute("status");
            if (status != null) {
        %>
            <h3 style="color: #004B87; font-weight: 600; margin-top:10px;">Report Status: <%= status %></h3>
        <%
            }
        %>
        <%
            String reported_to = (String) request.getAttribute("reported_to");
            if (reported_to != null) {
        %>
           <h3 style="color: #004B87; font-weight: 600; margin-top:10px;">You reported this computer problem to: <%=reported_to%></h3>
        <%
            } 
        %>

    </div>
</body>
</html>