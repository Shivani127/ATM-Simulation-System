package com.atmstimulation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConnectDB {
	
   
   public Connection connect() {
	String url="jdbc:mysql://localhost:3306/atmproject";
	//String sql="Select * from users where account_no=? AND pin=?";
    try{ 
    	return DriverManager.getConnection(url,"root","root");
    	
    }catch(Exception e) {
    	e.printStackTrace();
        return null;
     }
   }
}
