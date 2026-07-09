package university.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Conn {

    Connection connection;

    Statement statement;

   public Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql:///universitymanagement","root", "mysqlroot@123");
            statement = connection.createStatement();
            System.out.println("Statement created successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
