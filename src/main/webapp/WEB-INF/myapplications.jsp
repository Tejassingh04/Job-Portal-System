<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Application" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Applications</title>
</head>
<body>

<h1>My Applications</h1>

<%
List<Application> applications =
(List<Application>)request.getAttribute("applications");

if(applications != null){

    for(Application app : applications){
%>

<hr>

<h3><%= app.getJobTitle() %></h3>

<p>
<b>Status:</b>
<%= app.getStatus() %>
</p>

<%
    }
}
%>

</body>
</html>