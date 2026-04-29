<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.crud.model.User" %>
<%
    User user = (User) request.getAttribute("user");
    boolean isEdit = user != null;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= isEdit ? "Edit User" : "Add New User" %></title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/style.css">
</head>
<body>
<div class="container">
<h2><%= isEdit ? "Edit User" : "Add New User" %></h2>
<%
    String error = request.getParameter("error");
    if (error != null && !error.isEmpty()) {
%>
<div class="alert error"><%=error%></div>
<%
    }
%>

<form method="post" action="<%=request.getContextPath()%>/user/<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%=user.getId()%>">
    <% } %>
    <table>
        <tr>
            <td>Name:</td>
            <td><input type="text" name="name" value="<%= isEdit ? user.getName() : "" %>" required></td>
        </tr>
        <tr>
            <td>Email:</td>
            <td><input type="email" name="email" value="<%= isEdit ? user.getEmail() : "" %>" required></td>
        </tr>
        <tr>
            <td>Country:</td>
            <td><input type="text" name="country" value="<%= isEdit ? user.getCountry() : "" %>" required></td>
        </tr>
        <tr>
            <td colspan="2">
                <div class="form-actions">
                    <button class="btn" type="submit"><%= isEdit ? "Update" : "Save" %></button>
                    <a class="btn secondary" href="<%=request.getContextPath()%>/user/list">Cancel</a>
                </div>
            </td>
        </tr>
    </table>
</form>
</div>
</body>
</html>
