
package com.backend.core;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet{
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.print("<h1>welcome to resister servlet</h1>");
        
       //get the attributes from form on action submit
        String name = req.getParameter("user_name");
        String password = req.getParameter("user_password");
        String email = req.getParameter("user_email");
        String gender = req.getParameter("user_gender");
        String course = req.getParameter("user_course");
        String cond = req.getParameter("condition");
        
        if(cond != null){
            out.println("<h2> Name : "+ name + "<h2>");
            out.println("<h2> Password : " + password + "<h2>");
            out.println("<h2> Email : "+ email + "<h2>");
            out.println("<h2> Gender : " + gender + "<h2>");
            out.println("<h2> Course : " + course + "<h2>");
        }else{
            out.print("<h1>Your did not have Agreed Terms and Conditions!</h1>");
        }
    }
}