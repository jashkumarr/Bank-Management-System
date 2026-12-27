package bank.management.system;

import java.sql.*;

public class Conn {
    Connection connection;
    Statement statement;
    String url="jdbc:mysql://localhost:3306/banksystem";
    String username="root";
    // Replace with your own MySQL password
    String password="Your DataBase Password";

    public Conn(){
        try{
            connection = DriverManager.getConnection(url,username,password);
            statement = connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }


    }
}
