package com.backend.core;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// The @WebServlet annotation REPLACES web.xml. 
// This tells Tomcat: "If someone visits /api/hello, run this class."
@WebServlet(name = "FirstServlet", urlPatterns = {"/api/hello"})
public class firstServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Tell the browser what format to expect
        response.setContentType("text/html;charset=UTF-8");
        
        // 2. Open the network stream
        try (PrintWriter out = response.getWriter()) {
            // 3. Push the payload
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>System Status</title></head>");
            out.println("<body>");
            out.println("<h1>Server is LIVE!</h1>");
            out.println("<p>Tomcat 11 Engine is firing correctly, Bhava.</p>");
            out.println("<p>Client IP: " + request.getRemoteAddr() + "</p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}