package com.todoapp.dao;

import com.todoapp.model.Todo;
import com.todoapp.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TodoDAO {

    private static final String INSERT_TODO_SQL =
            "INSERT INTO todos (title, description, status) VALUES (?, ?, ?)";
    private static final String SELECT_TODO_BY_ID =
            "SELECT id, title, description, status FROM todos WHERE id = ?";
    private static final String SELECT_ALL_TODOS =
            "SELECT * FROM todos";
    private static final String DELETE_TODO_SQL =
            "DELETE FROM todos WHERE id = ?";
    private static final String UPDATE_TODO_SQL =
            "UPDATE todos SET title = ?, description = ?, status = ? WHERE id = ?";

    public void insertTodo(Todo todo) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_TODO_SQL)) {

            ps.setString(1, todo.getTitle());
            ps.setString(2, todo.getDescription());
            ps.setString(3, todo.getStatus());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Todo selectTodo(int id) {
        Todo todo = null;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_TODO_BY_ID)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String title = rs.getString("title");
                String description = rs.getString("description");
                String status = rs.getString("status");
                todo = new Todo(id, title, description, status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return todo;
    }

    public List<Todo> selectAllTodos() {
        List<Todo> todos = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT_ALL_TODOS)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String description = rs.getString("description");
                String status = rs.getString("status");
                todos.add(new Todo(id, title, description, status));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return todos;
    }

    public boolean deleteTodo(int id) {
        boolean rowDeleted = false;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_TODO_SQL)) {

            ps.setInt(1, id);
            rowDeleted = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowDeleted;
    }

    public boolean updateTodo(Todo todo) {
        boolean rowUpdated = false;
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_TODO_SQL)) {

            ps.setString(1, todo.getTitle());
            ps.setString(2, todo.getDescription());
            ps.setString(3, todo.getStatus());
            ps.setInt(4, todo.getId());

            rowUpdated = ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowUpdated;
    }
}