<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
    <button onclick="location.href='all'">get all member</button>
    <!-- 서블릿으로! -->

    <form action="all" method="post">
        <!-- 3. 서블릿의 포스트로 보낸다! -->
        <input type="text" name="n">
        <input type="text" name="a">
        <button>add</button>
    </form>
</body>
</html>