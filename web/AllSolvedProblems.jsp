<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, Package.ProblemRecord" %>

<%
    List<ProblemRecord> problems = (List<ProblemRecord>) request.getAttribute("problems");
    String error = (String) request.getAttribute("error");
    String message = (String) request.getAttribute("message");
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
        vertical-align: top;
    }
    th {
        background: #004B87;
        color: white;
    }
    tr:nth-child(even) { background: #f2f2f2; }
    tr.done { background-color: #d4edda !important; }

    textarea {
        width: 100%;
        resize: vertical;
    }

    h2 {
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
    button:hover { background: #002D52; }

    .error { color: red; text-align: center; font-weight: bold; margin-bottom: 15px;}
    .message { color: green; text-align: center; font-weight: bold; margin-bottom: 15px;}

    .btn {
        padding: 6px 12px;
        color: white;
        background-color: #004B87;
        border-radius: 4px;
        text-decoration: none;
        margin-left: 5px;
    }
    .btn:hover { background-color: #00335f; }

    .top-controls { text-align: center; margin-bottom: 20px; }
    .top-controls form { display: inline-block; margin: 5px; }
</style>
</head>

<body>

<img src="1.jpeg" alt="logo" style="width:120px; display:block; margin:auto;">
<h2>All Reported Problems</h2>

<% if (error != null) { %>
<div class="error"><%= error %></div>
<% } %>

<% if (message != null) { %>
<div class="message"><%= message %></div>
<% } %>

<div class="top-controls">

    <form action="AllSolvedProblems" method="post">
        <input type="hidden" name="action" value="deleteAll">
        <input type="password" name="admin_password" placeholder="Admin Password" required>
        <button type="submit" style="background:red;"
                onclick="return confirm('Are you sure you want to DELETE all records?');">Delete ALL</button>
    </form>

    <form action="AllSolvedProblems" method="post">
        <input type="hidden" name="action" value="deleteByDate">
        <input type="date" name="delete_date" required>
        <input type="password" name="admin_password" placeholder="Admin Password" required>
        <button type="submit" style="background:red;"
                onclick="return confirm('Are you sure you want to DELETE all records before the selected date?');">Delete Older Than Date</button>
    </form>
    
    <form action="AllSolvedProblems" method="get">
        <input type="text" name="searchReportedTo" placeholder="Search by Reported To" 
               style="padding:8px; width:250px;"
               value="<%= request.getAttribute("searchReportedTo") != null ? request.getAttribute("searchReportedTo") : "" %>">
        <button type="submit">Search</button>
    </form>

    <a href="index.jsp" class="btn">Go Back to Home Page</a>

    <a href="AllComputers" class="btn">Computer Inventory</a>
    
</div>
        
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
    <th>Save</th>
</tr>

<% if (problems != null) {
   for (ProblemRecord pr : problems) { %>

<tr class="<%= "Done".equals(pr.getStatus()) ? "done" : "" %>">

<td><%= pr.getId() %></td>
<td><%= pr.getProblemDescription() %></td>
<td><%= pr.getVenue() %></td>
<td><%= pr.getReporterName() %></td>
<td><%= pr.getReporterEmail() %></td>
<td><%= pr.getCreatedAt() %></td>

<form action="AllSolvedProblems" method="post">

<input type="hidden" name="action" value="update">
<input type="hidden" name="id" value="<%= pr.getId() %>">

<td>
    <input type="text" name="reported_to"
           value="<%= pr.getReportedTo() != null ? pr.getReportedTo() : "" %>">
</td>

<td>
    <strong><%= pr.getStatus() %></strong>
</td>

<td>
    <textarea name="steps" rows="3" <%= "Done".equals(pr.getStatus()) ? "readonly" : "" %>><%= pr.getSteps() != null ? pr.getSteps() : "" %></textarea>
</td>

<td>
    <% if (!"Done".equals(pr.getStatus())) { %>
        <input type="password" name="admin_password" placeholder="Password" required>
        <button type="submit">Save</button>
    <% } else { %>
        ✔ Completed
    <% } %>
</td>

</form>
</tr>

<% } } %>

</table>
</body>
</html>
