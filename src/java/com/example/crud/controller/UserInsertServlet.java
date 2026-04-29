package com.example.crud.controller;

import com.example.crud.dao.UserDao;
import com.example.crud.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/user/insert")
public class UserInsertServlet extends HttpServlet {
    private UserDao userDao;

    @Override
    public void init() {
        // Prepare DAO for insert operations.
        userDao = new UserDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // Read and trim form values.
        String name = ControllerHelper.trimValue(request.getParameter("name"));
        String email = ControllerHelper.trimValue(request.getParameter("email"));
        String country = ControllerHelper.trimValue(request.getParameter("country"));

        // Validate before hitting database.
        if (!ControllerHelper.isValidUserInput(name, email, country)) {
            response.sendRedirect(request.getContextPath() + "/user/new?error="
                    + ControllerHelper.encode("Please fill valid name, email, and country."));
            return;
        }

        // Build entity object and save it.
        User newUser = new User(name, email, country);
        try {
            userDao.insertUser(newUser);
        } catch (SQLException e) {
            response.sendRedirect(request.getContextPath() + "/user/new?error="
                    + ControllerHelper.encode("Failed to insert user."));
            return;
        }

        // On success go back to list page with success message.
        response.sendRedirect(request.getContextPath() + "/user/list?success="
                + ControllerHelper.encode("User added successfully."));
    }
}
