<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
        <%!
            private int x=12;
            public static int y=10;
            public String test(){
               return "hello";
            }
         %>
         
         <% 
            out.println(x);
            out.println(y);
            out.println(test());
         %>
         
</body>
</html>