/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.largeimage6;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author HP
 */
public class UpdateData7 {
    public static void main(String args[]){
        try{
            Connection con  = ConnectionProvider.getConnection();
            String q = "update table1 set tname = ?, tcity = ? where tid = ?";
            PreparedStatement pstmt = con.prepareStatement(q);
            
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            
            System.out.print("Enter name: ");
            String name = br.readLine();
            
            System.out.print("Enter city: ");
            String city = br.readLine();
            
            System.out.print("mention id where you have to change: ");
            int id = Integer.parseInt(br.readLine());
            
            pstmt.setString(1, name);
            pstmt.setString(2, city);
            pstmt.setInt(3, id);
            
            pstmt.executeUpdate();
            
            System.out.println("done....");
        
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
}
