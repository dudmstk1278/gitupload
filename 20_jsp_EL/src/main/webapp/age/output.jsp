<%--<%@ page import="com.es.el.age.Bean" %>--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%--    <%--%>
<%--        Bean bb = (Bean) request.getAttribute("bean");--%>

<%--    %>--%>

<%--    당신은 <%= bb.getBirth()%> 년생 이시군요, 당신의 나이는 ${bean.age}살 입니다.--%>

    당신은 ${bean.birth} 년생 이시군요, 당신의 나이는 ${bean.age}살 입니다.



    <a href="/EL_war_exploded" >돌아가기</a>

</body>
</html>
