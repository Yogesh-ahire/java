/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.backend.core;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Add extends HttpServlet{

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       int num1 = Integer.parseInt(req.getParameter("num1"));
       int num2 = Integer.parseInt(req.getParameter("num2"));
       int sum = num1 + num2 ;
       String addition = Integer.toString(sum);
       req.setAttribute("add", addition);
       RequestDispatcher rd = req.getRequestDispatcher("/product");
       rd.forward(req, resp);
    }
   
}
