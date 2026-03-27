<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*, Package.ComputerInventory"%>

<%
    List<ComputerInventory> computersList =
        (List<ComputerInventory>) request.getAttribute("computersList");
    String error = (String) request.getAttribute("error");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Computer Inventory</title>
    <style>
        body {
            font-family: Arial,sans-serif;
            background: #f6f8fb; 
            margin: 20px; 
        }
        header { 
            text-align:center; 
            margin-bottom: 10px;
        }
        header img {
            width:150px;
            display:block;
            margin: 0 auto 8px;
        }
        h2 {
            color:#004B87;
            margin-top:0;
        }
        .message, .error { 
            width: 80%;
            margin: 10px auto;
            padding: 10px;
            border-radius:8px;
            text-align:center;
            color:white;
        }
        .message { 
            background:#004B87;
        }
        .error { 
            background:#d9534f;
        }
        table {
            width: 98%;
            margin: auto;
            border-collapse: collapse;
            background: white; 
            box-shadow: 0 0 6px #ccc;
        }
        th, td {
            border:1px solid #004B87;
            padding:8px;
            text-align:center;
        }
        th {
            background:#004B87;
            color:white; 
        }
        input[type="text"], input[type="number"], input[type="date"] {
            width:120px;
            padding:4px;
            border:1px solid #ccc;
            border-radius:4px;
        }
        .delete-btn, .add-btn { 
            background:#004B87;
            color:white;
            border:none;
            padding:6px 10px;
            border-radius:5px;
            cursor:pointer;
        }
        .save-btn{
             background:goldenrod;
            color:white;
            border:none;
            padding:6px 10px;
            border-radius:5px;
            cursor:pointer;
        }
        .delete-btn {
            background:#c9302c;
        }
        .search-form {
            text-align:center; 
            margin: 12px 0;
        }
        .search-form input[type="text"] {
            width:220px;
            padding:6px;
            border-radius:6px;
            border:1px solid #ccc; 
        }
        .search-form button {
            padding:6px 10px;
            border-radius:6px;
            background:#004B87;
            color:white;
            border:none;
            cursor:pointer;
        }
        .search-form button:hover{
            background-color: #00345f;
        }
        
        .btn {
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
    </style>
</head>
<body>

<header>
    <img src="1.jpeg" alt="logo">
    <h2>Computer Inventory</h2>
</header>

<% if (message != null && !message.isEmpty()) { %>
    <div class="message"><%= message %></div>
<% } %>

<% if (error != null && !error.isEmpty()) { %>
    <div class="error"><%= error %></div>
<% } %>

<!-- Search -->
<form class="search-form" action="AllComputers" method="get">
    <input type="text" name="searchDepartment" placeholder="Search by Department"
           value="<%= request.getParameter("searchDepartment") != null ? request.getParameter("searchDepartment") : "" %>">
    <button type="submit">Search</button>
    <a href="index.jsp" class="btn">Go back to home page</a>

</form>

<table>
    <tr>
        <th>ID</th>
        <th>LabName</th>
        <th>Department</th>
        <th>HOD</th>
        <th>PC Number</th>
        <th>Lab Capacity</th>
        <th>Serial Number</th>
        <th>PC Brand</th>
        <th>Processor</th>
        <th>Memory</th>
        <th>Procurement</th>
        <th>Hard Drive</th>
        <th>Order Number</th>
        <th>OS</th>
        <th>Office</th>
        <th>Action</th>
    </tr>

    <tr style="background:#e8f0ff;">
        <form action="AllComputers" method="post">
            <td>Auto</td>
            <td><input type="text" name="LabName" /></td>
            <td><input type="text" name="Department" /></td>
            <td><input type="text" name="HOD" /></td>
            <td><input type="text" name="PC_Number" /></td>
            <td><input type="number" name="Lab_Capacity" /></td>
            <td><input type="text" name="Serial_Number" /></td>
            <td><input type="text" name="PC_Brand" /></td>
            <td><input type="text" name="Processor_Type" /></td>
            <td><input type="text" name="Memory_Installed" /></td>
            <td><input type="date" name="Procurement_Date" /></td>
            <td><input type="text" name="Hard_drive_typeANDsize" /></td>
            <td><input type="text" name="Purchase_Order_Number" /></td>
            <td><input type="text" name="Operating_System" /></td>
            <td><input type="text" name="Office_Installed" /></td>
            <td>
                <button type="submit" name="action" value="Add" class="add-btn">Add</button>
            </td>
        </form>
    </tr>

    <% if (computersList != null && !computersList.isEmpty()) {
           for (ComputerInventory c : computersList) { %>

        <tr>
            <form action="AllComputers" method="post">
                <input type="hidden" name="Id" value="<%= c.getId() %>" />
                <td><%= c.getId() %></td>
                <td><input type="text" name="LabName" value="<%= c.getLabName() %>" /></td>
                <td><input type="text" name="Department" value="<%= c.getDepartment() %>" /></td>
                <td><input type="text" name="HOD" value="<%= c.getHOD() %>" /></td>
                <td><input type="text" name="PC_Number" value="<%= c.getPC_Number() %>" /></td>
                <td><input type="number" name="Lab_Capacity" value="<%= c.getLab_Capacity() %>" /></td>
                <td><input type="text" name="Serial_Number" value="<%= c.getSerial_Number() %>" /></td>
                <td><input type="text" name="PC_Brand" value="<%= c.getPC_Brand() %>" /></td>
                <td><input type="text" name="Processor_Type" value="<%= c.getProcessor_Type() %>" /></td>
                <td><input type="text" name="Memory_Installed" value="<%= c.getMemory_Installed() %>" /></td>
                <td><input type="date" name="Procurement_Date" value="<%= c.getProcurement_Date() %>" /></td>
                <td><input type="text" name="Hard_drive_typeANDsize" value="<%= c.getHard_drive_typeANDsize() %>" /></td>
                <td><input type="text" name="Purchase_Order_Number" value="<%= c.getPurchase_Order_Number() %>" /></td>
                <td><input type="text" name="Operating_System" value="<%= c.getOperating_System() %>" /></td>
                <td><input type="text" name="Office_Installed" value="<%= c.getOffice_Installed() %>" /></td>
                <td>
                    <button type="submit" name="action" value="Save" class="save-btn"
                        onclick="return confirm('Are you sure you want to UPDATE this record?');">
                        Update
                    </button>
                    <button type="submit" name="action" value="Delete" class="delete-btn"
                        onclick="return confirm('Are you sure you want to DELETE this record?');">Delete</button>
                </td>
            </form>
        </tr>

    <% } } else { %>
        <tr><td colspan="16" style="text-align:center;">No computer records found.</td></tr>
    <% } %>

</table>
        </body>
</html>
