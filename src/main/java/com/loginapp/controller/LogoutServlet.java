package com.loginapp.controller;
import com.loginapp.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
  public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
      req.getSession().invalidate();   //used for logout
      res.sendRedirect("/login.jsp");
  }
}
