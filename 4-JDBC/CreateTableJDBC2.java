import java.sql.*;
public class CreateTableJDBC2 {
    public static void main(String args[]){

        try{
            //load driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTutorial","root","Yogesh23@hire");
            
            // create query
            String q = "create table table1(tid int(5) primary key auto_increament, tname varchar(100) not null, tcity varchar(50))";

            //create statement
            Statement stmt =  con.createStatement();

            //execute the statement
            stmt.executeUpdate(q);

            System.out.println("table created!");

            // close connection 
            con.close();


        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
