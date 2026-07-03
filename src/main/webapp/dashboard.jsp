<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-color:#f4f4f4;
    margin:20px;
}

h1{
    text-align:center;
}

.container{
    display:flex;
    flex-wrap:wrap;
    justify-content:center;
    gap:20px;
    margin-top:30px;
}

.card{
    background:white;
    width:250px;
    padding:20px;
    border-radius:10px;
    box-shadow:0 2px 8px rgba(0,0,0,0.2);
    text-align:center;
}

.card h3{
    margin-bottom:10px;
}

.card p{
    color:gray;
}

button{
    padding:10px 20px;
    border:none;
    border-radius:5px;
    cursor:pointer;
}

</style>

</head>
<body>

<h1>Welcome to Job Portal Dashboard</h1>

<div class="container">

<div class="card">
    <h3>Jobs & Internships</h3>
    <p>Browse available opportunities</p>

    <form action="ViewJobs" method="get">
        <button type="submit">Open</button>
    </form>
</div>

<div class="card">
    <h3>My Application</h3>
    <p>Review the Application</p>

    <form action="MyApplicationsServlet" method="get">
        <button type="submit">Open</button>
    </form>
</div>

<div class="card">
    <h3>Track Applications</h3>
    <p>Check your application status</p>

    <form action="#" method="get">
        <button type="submit">Open</button>
    </form>
    
</div>

<div class="card">
    <h3>Logout</h3>
    <p>Exit from portal</p>

    <form action="LogoutServlet" method="get">
        <button type="submit">Logout</button>
    </form>
</div>

</div>

</body>
</html>
