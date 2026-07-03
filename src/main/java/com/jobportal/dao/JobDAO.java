package com.jobportal.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.jobportal.db.*;
import com.jobportal.model.*;

public class JobDAO {
    public List<Job> getAllJobs(){
    	List<Job> jobs = new ArrayList<>();
    	try {
    		Connection con = DBConnection.getConnection();
    		String query = "SELECT * FROM jobs";
    		PreparedStatement ps = con.prepareStatement(query);
    		ResultSet rs = ps.executeQuery();
    		
    		while(rs.next()) {
    			Job job = new Job();
    			job.setId(rs.getInt("id"));
    			job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setLocation(rs.getString("location"));
                job.setSalary(rs.getString("salary"));
                job.setDescription(rs.getString("description"));
                job.setJobType(rs.getString("job_type"));

                jobs.add(job);
    		}
    	}catch(Exception e) {
    			e.printStackTrace();
    		}
    	return jobs;
    }
    
}
