<%@ page import="java.util.*, com.todoapp.model.Todo" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Todo List</title>
</head>
<body>
<h1>Todo List</h1>

<a href="todo?action=new">Add New Todo</a>
<br><br>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>

    <%
        List<Todo> listTodo = (List<Todo>) request.getAttribute("listTodo");
        if (listTodo != null) {
            for (Todo todo : listTodo) {
    %>
    <tr>
        <td><%= todo.getId() %></td>
        <td><%= todo.getTitle() %></td>
        <td><%= todo.getDescription() %></td>
        <td><%= todo.getStatus() %></td>
        <td>
            <a href="todo?action=edit&id=<%= todo.getId() %>">Edit</a>
            |
            <a href="todo?action=delete&id=<%= todo.getId() %>"
               onclick="return confirm('Are you sure?')">Delete</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
