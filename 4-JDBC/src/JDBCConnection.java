
//1. import requred package
import java.sql.*;

public class JDBCConnection {
    private static final String url = "jdbc:mysql://localhost:3306/collage";
    private static final String userName = "root";
    private static final String password = "Yogesh23@hire";

    public static void main(String[] args) {
        // 2 load the driver
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

            //3 create connection
            Connection con = DriverManager.getConnection(url,userName, password);

            //4 create statement
            Statement stm = con.createStatement();

           //5 execute query
            String query = "INSERT INTO student VALUES(104,'M3')"; //use different sql queries
            stm.executeUpdate(query);

            //6 close connection
            con.close();
            System.out.println("Process Completed!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}