package com.loginapp.filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.io.IOException;

@WebFilter("/register")
public class RegisterFilter implements Filter{
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        String u=req.getParameter("user");
        String p=req.getParameter("pass");
        if(u==null || u.length()<4 || p==null || p.length()<4){
            req.setAttribute("msg","Username and password must be at least 4 chars");
            req.getRequestDispatcher("register.jsp").forward(req,res);
            return;
        }
        chain.doFilter(req,res);
    }
}
