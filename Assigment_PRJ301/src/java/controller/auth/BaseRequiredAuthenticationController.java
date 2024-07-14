/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import model.User;

/**
 *
 * @author laptop lenovo
 */
public abstract class BaseRequiredAuthenticationController extends HttpServlet {

    private boolean isAuthenticated(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        return user != null;
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!isAuthenticated(request)) {
            response.getWriter().println("access denied!");
        } else {
            User user = (User) request.getSession().getAttribute("user");
            if (user.getLecturer() != null) {
                doGet(request, response, user, user.getLecturer());
            } else if (user.getStudent() != null) {
                doGet(request, response, user, user.getStudent());
            }
        }
    }

    protected abstract void doGet(HttpServletRequest request, HttpServletResponse response, User user, Object role) throws ServletException, IOException;
}
