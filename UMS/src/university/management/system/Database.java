package university.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    Connection connection;
    Statement statement;

    Database(){
        try{
            // Modern approach - driver is auto-loaded
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/universitymanagement?useSSL=false&allowPublicKeyRetrieval=true","root","@Soumya123");
            statement = connection.createStatement();
        }catch(Exception e){
            System.out.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}