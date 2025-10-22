<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, Package.ProblemRecord" %>

<%
    List<ProblemRecord> problems = (List<ProblemRecord>) request.getAttribute("problems");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Reported Problems</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f4f6f7;
            padding: 20px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
        }
        th {
            background: #004B87;
            color: white;
        }
        tr:nth-child(even) { background: #f2f2f2; }
        input[type="text"], input[type="password"] {
            padding: 5px;
            width: 100px;
        }
        h2{
            text-align: center;
            color: #004B87;
            font-size: 35px;
        }
        button {
            padding: 6px 12px;
            background: #004B87;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover {
            background: #002D52;
        }
        .error {
            color: red;
            font-weight: bold;
            margin-bottom: 15px;
        }
        img {
            margin-top: 20px;
            width: 120px;
            display: block;
            margin-left: auto;
            margin-right: auto;
  

}
    </style>
</head>
<body>
 <img src="1.jpeg" alt="logo"/>
<h2>All Reported Problems</h2>

<% if (error != null) { %>
    <div class="error"><%= error %></div>
<% } %>

<form action="AllSolvedProblems" method="get" style="text-align:center; margin-bottom:20px;">
    <input type="text" name="searchReportedTo" placeholder="Search by Reported To" 
           style="padding:8px; width:250px;">
    <button type="submit">Search</button>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Description</th>
        <th>Venue</th>
        <th>Reporter</th>
        <th>Email</th>
        <th>Created At</th>
        <th>Reported To</th>
        <th>Status</th>
        <th>Steps</th>
        <th>Update</th>
    </tr>

<% for (ProblemRecord pr : problems) { %>
    <tr>
        <td><%= pr.getId() %></td>
        <td><%= pr.getProblemDescription() %></td>
        <td><%= pr.getVenue() %></td>
        <td><%= pr.getReporterName() %></td>
        <td><%= pr.getReporterEmail() %></td>
        <td><%= pr.getCreatedAt() %></td>

        <form action="AllSolvedProblems" method="post">
            <input type="hidden" name="id" value="<%= pr.getId() %>">

            <td><input type="text" name="reported_to" value="<%= pr.getReportedTo() != null ? pr.getReportedTo() : "" %>"></td>
            <td><input type="text" name="status" value="<%= pr.getStatus() != null ? pr.getStatus() : "" %>"></td>
            <td><textarea name="steps" rows="3" cols="30"><%= pr.getSteps() != null ? pr.getSteps() : "" %></textarea></td>

            <td>
                <input type="password" name="admin_password" placeholder="Password" required>
                <button type="submit">Save</button>
            </td>
        </form>
    </tr>
<% } %>
</table>

</body>
</html>
