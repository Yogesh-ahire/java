/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.largeimage6;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JFileChooser;

/**
 *
 * @author HP
 */
public class LargeImage6 {

    public static void main(String[] args){
        try{
             Connection con = ConnectionProvider.getConnection();
             
             String q = "insert into images(pic) values(?)";
             
             PreparedStatement pstmt = con.prepareStatement(q);
             
             JFileChooser jfc = new JFileChooser();
             
             jfc.showOpenDialog(null);
             
             File file = jfc.getSelectedFile();
             
             FileInputStream fin = new FileInputStream(file);
             
             pstmt.setBinaryStream(1, fin, fin.available());
             
             pstmt.executeUpdate();
             
             System.out.println("Done......!");
             
        }catch(Exception e){
            e.printStackTrace();
        }
      
        
    }
}
