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

<span style="
padding:5px 10px;
background:#e8f5e9;
border-radius:5px;
font-weight:bold;">
<%= app.getStatus() %>
</span>

</p>

<%
    }
}
%>

</body>
</html>