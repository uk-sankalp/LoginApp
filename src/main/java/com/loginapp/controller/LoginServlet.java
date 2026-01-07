package com.loginapp.controller;

import com.loginapp.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        System.out.println("Login servlet hit");
        String username=req.getParameter("user");
        String password=req.getParameter("pass");

        UserService service=new UserService();
        if(service.login(username,password)){
            HttpSession session=req.getSession();
            session.setAttribute("user",username);
            req.getRequestDispatcher("/dashboard.jsp").forward(req,res);
        }
        else{
            req.setAttribute("msg","Invalid Credentials");
            req.getRequestDispatcher("/login.jsp").forward(req,res);
        }
    }
}
