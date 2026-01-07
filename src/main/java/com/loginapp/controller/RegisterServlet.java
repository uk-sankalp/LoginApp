package com.loginapp.controller;
import com.loginapp.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;


//@WebServlet("/register")
//public class RegisterServlet extends HttpServlet {
//    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
//        System.out.println("Register servlet hit");
//        String username=req.getParameter("user");
//        String password=req.getParameter("pass");
//        String email=req.getParameter("email");
//        UserService service=new UserService();
//        if(service.register(username,password,email)){
//            res.sendRedirect(req.getContextPath() + "/login.jsp");
//        }
//        else{
//            req.setAttribute("msg","Username already exists or invalid");
//            req.getRequestDispatcher("/register.jsp").forward(req,res);
//        }
//    }
//}

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        System.out.println("Register servlet hit");

        String username = req.getParameter("user");
        String password = req.getParameter("pass");
        String email    = req.getParameter("email");

        System.out.println("Username = " + username);
        System.out.println("Password = " + password);
        System.out.println("Email = " + email);

        UserService service = new UserService();

        try {
            if(service.register(username, password, email)) {
                res.sendRedirect(req.getContextPath() + "/login.jsp");
            } else {
                req.setAttribute("msg", "Username already exists or invalid");
                req.getRequestDispatcher("/register.jsp").forward(req, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("msg","Something went wrong");
            req.getRequestDispatcher("/register.jsp").forward(req,res);
        }
    }
}

