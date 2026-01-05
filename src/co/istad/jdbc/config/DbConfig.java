package co.istad.jdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConfig {


    // Singleton Pattern
    private static Connection conn;

    public static Connection getInstance() {
        return conn;
    }

    // initialize connection object
    public static void init(){
        // Foundation step of JDBC
        //1. Load driver
        if (conn==null){
            try {

                Class.forName("org.postgresql.Driver");


            }catch (ClassNotFoundException e){
                System.out.println("driver load failed: "+e.getMessage());

            }
            //2.Define connection URL
            final String URL= "jdbc:postgresql://localhost:5432/a01";
            final String USER = "postgres";
            final String PASSWORD = "111999";

            //3. Establish connection
            try {
                conn = DriverManager.getConnection(URL,USER,PASSWORD);

            }catch (SQLException e){
                System.out.println("Error SQL: "+ e.getMessage());
            }

        }
        else {
            System.out.println("Connection already initialized");
        }

    }
    }



