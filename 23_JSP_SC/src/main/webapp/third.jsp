<%--
  Created by IntelliJ IDEA.
  User: dudms
  Date: 2026-03-17
  Time: 오후 1:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>third page~~~</h1>

파라미터 : ${param.a}
<br>
어트리뷰트 : ${b}
<hr>
세션 : ${c} <br>
세션 : ${sessionScope.c} <br>
쿠키 : ${cookie.d.value}
</body>
</html>
