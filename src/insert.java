import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class insert {
    static void main(String[] args) throws Exception{


        String url = "jdbc:mysql://localhost:3306/project";
        String username = "root";
        String password = "Rakshita@2001";
        String sql ="insert into student values(?,?,?)";
        Connection c = DriverManager.getConnection(url, username, password);
        PreparedStatement p= c.prepareStatement(sql);
        p.setInt(1,3);
        p.setString(2,"rakshi");
        p.setInt(3,90);
      int row=  p.executeUpdate();
System.out.println(row);


    }
}