
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1> - edit page -</h1>
<form action="user-edit" method="post">
  <!-- <form>을 사용하는 이유는 사용자가 입력한 데이터를 서버로 보내기 위해서 -->
<div class="info-wrap">
  <div class="info-row">
    <div>ID. </div>
    <div>${sessionScope.user.id}</div>
  </div>

  <div class="info-row">
    <div>PW. </div>
    <div><input name="pw" type="text" value="${sessionScope.user.pw}"></div>
  </div>
  <!-- 세션에 저장된 사용자의 비밀번호 값이 input의 기본값으로 들어가도록 한 것 -->

  <div class="info-row">
    <div>NAME. </div>
    <div><input name="name" type="text" value="${sessionScope.user.name}"></div>
  </div>

  <div>
    <!-- 버튼 클릭하면 요청 보내기 -->
    <button class="movie-btn" onclick="">done</button>
    <button type="button" class="movie-btn" onclick="history.back()">cancel</button>
    <!-- <button> 태그에서 type="button"을 명시한 이유는 폼(form) 제출을 막기 위해서
        HTML에서 <button>의 기본 타입은: 기본값은 type="submit" 입니다.
        type 없이하면 클릭하면: 서버로 데이터 전송됨 (submit 발생)
        폼 제출을 막고 단순한 클릭 이벤트만 실행하기 위해 type="button"을 작성
    -->

    <div class="confirm" style="display: none">
      your every data will be gone. are you sure? <br>
      <form action="user-delete" method="post">
        <input type="password" name="pw"><button class="movie-btn conf">confirm</button>
      </form>
    </div>

  </div>

</div>
</form>
</body>
</html>
