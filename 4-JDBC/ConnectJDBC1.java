import java.sql.*;

class ConnectJDBC1{

    public static void main(String args[]){
        try{

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbcTutorial","root","Yogesh23@hire"); 

            if(con.isClosed()){
                System.out.println("connection is not established!");
            }else{
                System.out.println("connected success fully!");
            }

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}