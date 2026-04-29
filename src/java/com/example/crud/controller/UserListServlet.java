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
import java.util.List;

@WebServlet("/user/list")
public class UserListServlet extends HttpServlet {
    private UserDao userDao;

    @Override
    public void init() {
        // Create DAO once for this servlet lifecycle.
        userDao = new UserDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Fetch all users from database.
            List<User> userList = userDao.selectAllUsers();
            // Put list in request scope so JSP can read it.
            request.setAttribute("listUser", userList);
            // Forward to list JSP view.
            RequestDispatcher dispatcher = request.getRequestDispatcher("/views/user-list.jsp");
            dispatcher.forward(request, response);
        } catch (SQLException ex) {
            // Wrap SQL exception for container-friendly handling.
            throw new ServletException(ex);
        }
    }
}
