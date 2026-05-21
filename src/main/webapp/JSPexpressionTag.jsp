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
            int z=x+y;
            public String test(){
               return "hello";
            }
         %>
         
         <%= x%>
         <%= y %>
         <%= z%>
         <%=test() %>

</body>
</html>