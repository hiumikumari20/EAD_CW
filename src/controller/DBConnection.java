/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Nitro 5
 */
public class DBConnection {
    public static Connection getConnection(){
        Connection con = null;
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            String url = "jdbc:mysql://localhost:3307/hotel_management_system";
            String username = "root";
            String password = "";
            
            con = DriverManager.getConnection(url, username, password);
        }catch(Exception e){
            System.out.println("Database Connection Error: "+ e.getMessage());
        }
        return con;
    }
}
