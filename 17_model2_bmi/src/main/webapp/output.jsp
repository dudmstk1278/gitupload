<%@ page import="com.es.bmi.BmiVo" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<% BmiVo bmivo = (BmiVo) request.getAttribute("bmiVo"); %>


<div><h1>결과</h1></div>

<div>

    <h1>이름 : <%=bmivo.getName()%>
    </h1>
    <br>
    <h1>키 : <%=bmivo.getHeight()%>
    </h1>
    <br>
    <h1>몸무게 : <%=bmivo.getWeight()%>
    </h1>
    <br>
    <h1>BMI : <%=bmivo.getBmi()%>
    </h1>
    <br>
    <h1>당신은 <%= bmivo.getResult()%> 입니다.</h1>

    <button onclick="history.back()">다시하기!</button>

</div>
</body>
</html>
