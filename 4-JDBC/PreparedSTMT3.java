import java.sql.*;
public class PreparedSTMT3 {
    public static void main(String args[]){
        String URL = "jdbc:mysql://localhost:3306/jdbcTutorial";
        String INFO = "root";
        String PASSSWORD = "Yogesh23@hire";

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, INFO, PASSSWORD);

            String q = "insert into table1(tname, tcity) values(?,?)";

            PreparedStatement pstmt = con.prepareStatement(q);

            pstmt.setString(1, "yogesh ahire");
            pstmt.setString(2, "dhule");

            pstmt.executeUpdate();

            System.out.println("inserted....");

            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
