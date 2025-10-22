<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="tut.css">
    <title>Admin Login</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f2f3f4;
            text-align: center;
            padding-top: 100px;
        }
        form {
            background-color: white;
            display: inline-block;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        input {
            margin: 10px;
            padding: 10px;
            width: 220px;
        }
        button {
            padding: 10px 20px;
            background-color: #004B87;
            border: none;
            color: white;
            border-radius: 5px;
        }
        button:hover {
            background-color: #002D52;
        }
        .error {
            color: red;
        }
    </style>
</head>
<body>

    <form action="AdminLogin" method="post">
        <img src="1.jpeg">
        <h2>Admin Login</h2>

        <% String error = (String) request.getAttribute("error"); %>
        <% if (error != null) { %>
            <div class="error"><%= error %></div>
        <% } %>

        <input type="password" name="password" placeholder="Enter password" required><br>
        <button type="submit">Login</button>
    </form>

</body>
</html>
