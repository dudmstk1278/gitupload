<%@ page import="com.es.test.PayVO" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<% PayVO payvo = (PayVO) request.getAttribute("pay"); %>


    <%=payvo.getCnt()%>명이서 <%= payvo.getMoney()%>원 나왔네요.
    한 사람 당 <%= payvo.getPerCost()%>원. <%=payvo.getName()%>에게 카뱅송금 하세요!

</body>
</html>
