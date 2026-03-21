
//1. import requred package
import java.sql.*;
import java.util.Scanner;

public class PreparedStatement {
    private static final String url = "jdbc:mysql://localhost:3306/collage";
    private static final String userName = "root";
    private static final String password = "Yogesh23@hire";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 2 load the driver
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            //3 create connection
            Connection con = DriverManager.getConnection(url,userName, password);

            //4 create statement
            PreparedStatement pstm = con.prepareStatement("INSERT INTO student VALUES(?,?)");

           //5 execute query
//            pstm.setInt(1, 1001);
//            pstm.setString(2, "vijaypal");

//            pstm.executeUpdate();

           // User input
            System.out.print("Enter Student ID = ");
            int id = sc.nextInt();

            System.out.print("Enter Student Name = ");
            String name = sc.next();

            pstm.setInt(1, id);
            pstm.setString(2, name);

            pstm.executeUpdate();

            //6 close connection
            con.close();
            System.out.println("Process Completed!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}