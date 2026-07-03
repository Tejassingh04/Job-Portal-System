<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <form action="LoginServlet" method="post">
     <label>Email: </label> 
     <input type="email" name="email"><br><br>
     <label>Password: </label> 
     <input type="password" name="password"><br><br>
     <button type="submit">Login</button>
     
     </form>
     
</body>
</html>