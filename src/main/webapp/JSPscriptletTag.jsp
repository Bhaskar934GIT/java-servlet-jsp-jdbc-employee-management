<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <%
    
     int x=10; //local variable
     System.out.println(x);
     out.print(x);
     System.out.println("100");
     
       for(int i=0;i<10;i++){
    	   System.out.println(i);
       }
      
       request.setAttribute("x", "hello");
       out.println(request.getAttribute("x"));
     %>
</body>
</html>