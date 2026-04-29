package com.example.crud.controller;

import com.example.crud.dao.UserDao;
import com.example.crud.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/user/update")
public class UserUpdateServlet extends HttpServlet {
    private UserDao userDao;

    @Override
    public void init() {
        // Prepare DAO for update operations.
        userDao = new UserDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id;
        try {
            // Parse id first because update needs target row id.
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendRedirect(request.getContextPath() + "/user/list?error="
                    + ControllerHelper.encode("Invalid user id."));
            return;
        }

        // Read and trim form fields.
        String name = ControllerHelper.trimValue(request.getParameter("name"));
        String email = ControllerHelper.trimValue(request.getParameter("email"));
        String country = ControllerHelper.trimValue(request.getParameter("country"));

        // Validate user input before update.
        if (!ControllerHelper.isValidUserInput(name, email, country)) {
            response.sendRedirect(request.getContextPath() + "/user/edit?id=" + id + "&error="
                    + ControllerHelper.encode("Please fill valid name, email, and country."));
            return;
        }

        // Build model object and update database row.
        User user = new User(id, name, email, country);
        try {
            userDao.updateUser(user);
        } catch (SQLException e) {
            response.sendRedirect(request.getContextPath() + "/user/edit?id=" + id + "&error="
                    + ControllerHelper.encode("Failed to update user."));
            return;
        }

        // Navigate back to list page with success alert.
        response.sendRedirect(request.getContextPath() + "/user/list?success="
                + ControllerHelper.encode("User updated successfully."));
    }
}
