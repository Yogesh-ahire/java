import java.sql.*;
import java.io.*;

public class ImageSave5 {
    public static void main(String args[]) {
        String URL = "jdbc:mysql://localhost:3306/jdbcTutorial";
        String INFO = "root";
        String PASSSWORD = "Yogesh23@hire";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, INFO, PASSSWORD);

            String q = "insert into images(pic) values(?)";

            PreparedStatement pstmt = con.prepareStatement(q);

            FileInputStream fin = new FileInputStream("C:\\Users\\HP\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-11-07 074632.png");

            pstmt.setBinaryStream(1, fin, fin.available());

            pstmt.executeUpdate();

            System.out.println("inserted....");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}