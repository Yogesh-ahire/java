/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.backend.core;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author HP
 */
public class Product extends HttpServlet{

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       int num1 = Integer.parseInt(req.getParameter("num1"));
       int num2 = Integer.parseInt(req.getParameter("num2"));
       String addition = (String)req.getAttribute("add");
       
       int product = num1*num2;
       String multiplication = Integer.toString(product);
       
       resp.setContentType("text/html");
       
       PrintWriter out = resp.getWriter();
       out.println("<h1>User Inputes are: </h1>" + num1 + "and "+ num2);
       out.println("<h1>Additon: </h1>" + addition);
       out.println("<h1>Multiplication: </h1>" + multiplication);
    }
    
}
