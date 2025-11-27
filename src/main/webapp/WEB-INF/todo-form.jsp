<%@ page import="com.todoapp.model.Todo" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Todo Form</title>
</head>
<body>

<%
    Todo todo = (Todo) request.getAttribute("todo");
    boolean isEdit = (todo != null);
%>

<h1><%= isEdit ? "Edit Todo" : "Add New Todo" %></h1>

<form action="todo" method="get">
    <!-- action decides insert/update -->
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">

    <% if (isEdit) { %>
        <input type="hidden" name="id" value="<%= todo.getId() %>">
    <% } %>

    <label>Title:</label><br>
    <input type="text" name="title" required
           value="<%= isEdit ? todo.getTitle() : "" %>"><br><br>

    <label>Description:</label><br>
    <textarea name="description" rows="4" cols="30"><%= isEdit ? todo.getDescription() : "" %></textarea><br><br>

    <label>Status:</label><br>
    <select name="status">
        <option value="PENDING" <%= isEdit && "PENDING".equals(todo.getStatus()) ? "selected" : "" %>>PENDING</option>
        <option value="DONE" <%= isEdit && "DONE".equals(todo.getStatus()) ? "selected" : "" %>>DONE</option>
    </select><br><br>

    <input type="submit" value="<%= isEdit ? "Update" : "Save" %>">
</form>

<br>
<a href="todo?action=list">Back to List</a>

</body>
</html>
