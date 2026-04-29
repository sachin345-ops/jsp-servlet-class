package com.example.crud.controller;

import com.example.crud.dao.UserDao;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/user/delete")
public class UserDeleteServlet extends HttpServlet {
    private UserDao userDao;

    @Override
    public void init() {
        // Prepare DAO for delete operation.
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id;
        try {
            // Parse id from query string.
            id = Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException ex) {
            response.sendRedirect(request.getContextPath() + "/user/list?error="
                    + ControllerHelper.encode("Invalid user id."));
            return;
        }

        try {
            // Delete selected user row.
            boolean deleted = userDao.deleteUser(id);
            if (deleted) {
                response.sendRedirect(request.getContextPath() + "/user/list?success="
                        + ControllerHelper.encode("User deleted successfully."));
            } else {
                response.sendRedirect(request.getContextPath() + "/user/list?error="
                        + ControllerHelper.encode("User not found or delete failed."));
            }
        } catch (SQLException ex) {
            // Handle database failure with user-friendly message.
            response.sendRedirect(request.getContextPath() + "/user/list?error="
                    + ControllerHelper.encode("Delete failed due to database error."));
        }
    }
}
