<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <form action="registerservlet" method="post">
     <label> Name: </label> 
     <input type="text" name="name"><br><br>
     <label>Email: </label> 
     <input type="email" name="email"><br><br>
     <label>Password: </label> 
     <input type="password" name="password"><br><br>
     <label>Phone Number: 
     </label> <input type="tel" name="phone"><br><br>
     <button type="submit">Register</button>
     
     </form>

</body>
</html>