<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.crud.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User List</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css">
</head>
<body>
<div class="container">
<h2>User List</h2>
<p><a class="btn" href="<%=request.getContextPath()%>/user/new">Add New User</a></p>
<%
    String success = request.getParameter("success");
    String error = request.getParameter("error");
    if (success != null && !success.isEmpty()) {
%>
<div class="alert success"><%=success%></div>
<%
    }
    if (error != null && !error.isEmpty()) {
%>
<div class="alert error"><%=error%></div>
<%
    }
%>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Country</th>
        <th>Action</th>
    </tr>
    <%
        List<User> listUser = (List<User>) request.getAttribute("listUser");
        if (listUser != null) {
            for (User user : listUser) {
    %>
    <tr>
        <td><%=user.getId()%></td>
        <td><%=user.getName()%></td>
        <td><%=user.getEmail()%></td>
        <td><%=user.getCountry()%></td>
        <td>
            <a href="<%=request.getContextPath()%>/user/edit?id=<%=user.getId()%>">Edit</a>
            <a href="<%=request.getContextPath()%>/user/delete?id=<%=user.getId()%>"
               onclick="return confirm('Delete this user?');">Delete</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
</div>
</body>
</html>
