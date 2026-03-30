<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insert title here</title>

</head>
<body>

<div>
    <div>변환결과</div>
    <div>${unit.num} <span>${unit.unit}</span></div>
    <div>↓</div>
    <div>${unit.result2} <span>${unit.convertUnit}</span></div>
    <div>
        <button onclick="history.back()">돌아가기</button>
    </div>
</div>


</body>
</html>