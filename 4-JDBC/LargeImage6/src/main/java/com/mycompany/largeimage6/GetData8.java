/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.largeimage6;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author HP
 */
public class GetData8 {
    public static void main(String args[]){
        try{
            Connection con = ConnectionProvider.getConnection();
            String q = "Select * from table1";
            Statement stmt = con.createStatement();
            ResultSet set = stmt.executeQuery(q);
            
            while(set.next()){
                int id = set.getInt("tid");
                String name = set.getString("tname");
                String city = set.getString("tcity");
                
                System.out.println("id: " + id + " name: " + name + " city: " + city);        
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        
    }
}
