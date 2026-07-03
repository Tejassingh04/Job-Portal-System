package com.jobportal.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.jobportal.model.Application;
import com.jobportal.db.DBConnection;

public class ApplicationDAO {

    public boolean applyJob(Application app){

        try {

            Connection con = DBConnection.getConnection();

            String query =
            "INSERT INTO applications(user_id,job_id,status) VALUES(?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, app.getUserId());
            ps.setInt(2, app.getJobId());
            ps.setString(3, app.getStatus());

            int rows = ps.executeUpdate();

            if(rows > 0){
                return true;
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    public List<Application> getApplicationsByUserId(int userId){

        List<Application> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            String query =
            "SELECT a.*, j.title FROM applications a " +
            "JOIN jobs j ON a.job_id = j.id " +
            "WHERE a.user_id = ?";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Application app = new Application();

                app.setId(rs.getInt("id"));
                app.setUserId(rs.getInt("user_id"));
                app.setJobId(rs.getInt("job_id"));
                app.setStatus(rs.getString("status"));
                app.setJobTitle(rs.getString("title"));

                list.add(app);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

}
