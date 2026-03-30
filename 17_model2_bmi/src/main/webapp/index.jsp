<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
    <div>BMI 검사</div>
    <form action="hello-servlet">
        <div>
            <div>
                <div>이름</div>
                <input name = "name">
                <div>키(CM)</div>
                <input name = "height">
                <div>체중(KG)</div>
                <input name = "weight">
            </div>
            <button>계산</button>
        </div>


    </form>


</body>
</html>