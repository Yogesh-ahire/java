import java.sql.*;
import java.io.*;

public class DynamicInput4 {
     public static void main(String args[]){
        String URL = "jdbc:mysql://localhost:3306/jdbcTutorial";
        String INFO = "root";
        String PASSSWORD = "Yogesh23@hire";

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, INFO, PASSSWORD);

            String q = "insert into table1(tname, tcity) values(?,?)";

            PreparedStatement pstmt = con.prepareStatement(q);

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Enter Name: ");
            String name = br.readLine();
            System.out.print("Enter city: ");
            String city = br.readLine();

            pstmt.setString(1, name);
            pstmt.setString(2, city);

            pstmt.executeUpdate();

            System.out.println("inserted....");

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
