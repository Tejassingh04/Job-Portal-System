<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Jobs</title>
</head>
<body>
     <h1>Available Jobs and Internships</h1>
     <%
     List<Job> jobs = (List<Job>) request.getAttribute("jobs");
     
     if(jobs != null){
    	 for(Job job : jobs){
    %>
    <hr>
    <h3><%= job.getTitle() %></h3>
    <p><b>Company:</b> <%= job.getCompany() %></p>
    <p><b>Location:</b> <%= job.getLocation() %></p>
    <p><b>Salary:</b> <%= job.getSalary() %></p>
    <p><b>Type:</b> <%= job.getJobType() %></p>
    <p><b>Description:</b> <%= job.getDescription() %></p>
    <form action="ApplyJobServlet" method="post">

    <input type="hidden"
           name="jobId"
           value="<%= job.getId() %>">

    <button type="submit">
        Apply Now
    </button>

</form>

<%
    }
}
%>		 
</body>
</html>