package com.jobportal.dao;

import com.jobportal.model.*;
import java.sql.*;
import com.jobportal.db.*;

public class UserDAO {
    public boolean registerUser(User user) {
    	try {
    		Connection con = DBConnection.getConnection();
    		String query = "INSERT INTO users(name, email, password, phone) VALUES(?,?,?,?)";
    		PreparedStatement ps = con.prepareStatement(query);
    		ps.setString(1, user.getName());
    		ps.setString(2, user.getEmail());
    		ps.setString(3, user.getPassword());
    		ps.setString(4, user.getPhone());
    		
    		int rows = ps.executeUpdate();
    		if(rows > 0) {
    			return true;
    		}
    		
    		return true;
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return false;
    }
    
    public boolean loginUser(String email, String password) {
    	try {
    		Connection con = DBConnection.getConnection();
    		String query = "SELECT * FROM users WHERE email=? AND password=?";
    		
    		PreparedStatement ps = con.prepareStatement(query);
    		ps.setString(1, email);
    		ps.setString(2, password);
    		
    		ResultSet rs = ps.executeQuery();
    		if(rs.next()) {
    			return true;
    		}
    	}
    		catch(Exception e) {
    			e.printStackTrace();
    		}
    		return false;
    	}
    }

