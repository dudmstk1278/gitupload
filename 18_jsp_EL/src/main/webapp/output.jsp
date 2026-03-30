<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>

<%--<%Student s = (Student) request.getAttribute("student");%>--%>


<body>
<!-- 인덱스 n -->
<%--<h1>이름 : <%= request.getParameter("n")%>--%>
<%--</h1>--%>
<%--<h1>중간 : <%= s.getMid()%>--%>
<%--</h1>--%>
<%--<h1>기말 : <%= s.getLast()%>--%>
<%--</h1>--%>
<%--<h1>평점 : <%= s.getAvg()%>--%>
<%--</h1>--%>
<%--<h1>등급 : <%= s.getGrade()%>--%>
<%--</h1>--%>

<%--
    .jsp 파일에 자바를 쓰는 경우
    - 값 읽으려고
    - 조건문, 반복문
    - 출력 형식 때문에 String.format()

    EL (Expression Language)
    - 값 읽을 때 사용
    - 연산자 사용 가능함
    - import가 필요 없음
    - 값이 없으면 넘어감.

    EL로
    - 파라미터 읽는 방법 : ${param.이름}
    - attribute 읽는 방법 : ${애트리뷰트 이름}
    - object 읽는 방법 : ${이름.멤버변수}

    기본형[] or ArrayList<> : ${이름[인덱스]}
    객체[]                 : ${이름[인덱스].멤버변수}
    *멤버변수는 특정 객체(혹은 클래스)에 소속된 변수이고, 전역변수는 프로그램 어디서든 접근할 수 있는 공용 변수
--%>

<hr>
이름 : ${param.n} <br>
중간 : ${param.m} <br>
기말 : ${student.last} <br>
평점 : ${student.avg} <br>
등급 : ${student.grade} <br>
<%--스튜던트 자바 파일에서 보고 적은 것!--%>

<hr>
a : ${a} <br>
b : ${b} <br>
c : ${c[0]}, ${c[1]}, ${c[2]}, ${c[3]} <br>s
d : ${d[0].grade}, ${d[1].name} <br>

<hr>
${students} <br>
${students[1].name}

<%--1번 학생의 이름 / 등급 --%>
${students[0].name} / ${students[0].grade}

<%--3번 학생의 이름, 평점, 등급--%>
${students[2].name}, ${students[2].avg},${students[2].grade} <br>


</body>
</html>
