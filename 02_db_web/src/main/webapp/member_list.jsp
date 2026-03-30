<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="member.css">
    <script>
    function deleteMember(nooo){
       let ok = confirm("really want to delete?");
       if(ok){
           <!--삭제 관련 컨트롤러 만들기 -->
           location.href='del?num='+nooo;
       }
    }

    function updateMemberName(nnn, naaame){
        // name에 바꾸고 싶어서 입력한 이름이 저장됨!
        let name = prompt('really want to update?', naaame);
        // alert(name);
        if(name != "" && name != null){
        //doGet 요청 의미
        location.href = 'update?num=' + nnn + '&name=' + name;
        }


    }
    </script>
</head>

<body>
<div class="member-container">
    <c:forEach var="m" items="${members}">
        <div class="member-card">
            <div class="member-name" ><span onclick="updateMemberName('${m.no}', '${m.name}')">${m.name}</span></div>
            <span class="member-age">${m.age}세</span>
            <!--function 버튼에 만들기 -->
            <!--삭제 위해 pk필요하기에 no를 넘겨줌 -->
            <div><button onclick="deleteMember(${m.no})">del</button></div>
        </div>
    </c:forEach>
</div>
</body>
</html>
