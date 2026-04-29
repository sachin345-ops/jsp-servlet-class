package com.example.crud.controller;

import com.example.crud.dao.UserDao;
import com.example.crud.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/user/edit")
public class UserEditFormServlet extends HttpServlet {
    private UserDao userDao;

    @Override
    public void init() {
        // Prepare DAO for read-by-id operation.
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Read user id from query parameter.
            int id = Integer.parseInt(request.getParameter("id"));
            // Fetch user to prefill edit form.
            User existingUser = userDao.selectUser(id);
            request.setAttribute("user", existingUser);
            // Forward to shared form JSP.
            RequestDispatcher dispatcher = request.getRequestDispatcher("/views/user-form.jsp");
            dispatcher.forward(request, response);
        } catch (NumberFormatException | SQLException ex) {
            // If id is invalid or DB fails, return to list with error.
            response.sendRedirect(request.getContextPath() + "/user/list?error="
                    + ControllerHelper.encode("Unable to open edit form."));
        }
    }
}
