<%@ page import="com.es.el.pay.Result" %>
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
	// 값 받고
	Result r = (Result) request.getAttribute("rr");
	
	%>
	
	
	번돈 : <%=request.getParameter("earn")%>
	쓴돈 : <%=r.getSpend()%>
	남은돈 : <%=r.getRemain() %>

<a href="/EL_war_exploded" >돌아가기</a>

</body>
</html>