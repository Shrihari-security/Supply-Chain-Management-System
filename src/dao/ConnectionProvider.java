/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package dao;
//import java.sql.Connection;
//import java.sql.DriverManager;
////{}()"":
///**
// *
// * @author HP
// */
//public class ConnectionProvider {
//    
//    public static Connection getCon(){
//        try{
//            Class.forName("com.mysql.jdbc.driver");
//            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory?useSSL=false","root","shrihari17");
//            return con;
//        }
//        catch(Exception e ){
//            System.out.print(e);
//            return null;
//        }
//    }
//    
//}
package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionProvider {
    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL driver
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory",
                "root",
                "shrihari17"
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace(); // or log the error
            return null;
        }
    }
}
