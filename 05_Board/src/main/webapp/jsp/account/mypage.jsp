
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1> - my page -</h1>
<div class="info-wrap">
  <div class="info-row">
    <div>ID. </div>
    <div>${sessionScope.user.id}</div>
  </div>

  <!-- JSP에서 [sessionScope.user.id]라고 쓴 이유는
  "수많은 보관함 중에서 반드시 '세션(Session)'이라는 보관함에 들어있는 데이터를 꺼내겠다"고 명시적으로 선언한 것
   sessionScope: 브라우저가 닫히기 전까지 계속 유지되는 사물함 (로그인 정보 등)
   DAO에서 세션 만듦.
   -->

  <div class="info-row">
    <div>PW. </div>
    <div>${sessionScope.user.pw}</div>
  </div>

  <div class="info-row">
    <div>NAME. </div>
    <div>${sessionScope.user.name}</div>
  </div>

  <div>
    <!-- 버튼 클릭하면 요청 보내기 -->
    <button class="movie-btn" onclick="location.href='user-edit'">edit</button>
    <button class="movie-btn" onclick="deleteUser()">delete</button>

    <div class="confirm" style="display: none">
      your every data will be gone. are you sure? <br>
      <form action="user-delete" method="post">
        <input type="password" name="pw"><button class="movie-btn conf">confirm</button>
      </form>
    </div>

  </div>

</div>

<script>
  function deleteUser() {
    // let ok = confirm('Are you sure?');
    // if (ok) {
    //   location.href='user-delete'
    // }
    document.querySelector('.confirm').style.display = 'block';
    // 이 코드는 웹 프로그래밍 언어 JavaScript를 사용해 브라우저에 보이는 화면의 특정 요소를 강제로 나타나게 만드는 명령어
    // document.querySelector('.confirm') -> "찾아라!" 단계
    // style.display: "그 요소의 스타일 중 '보여주기' 속성을..." 이라는 뜻
    // = 'block'; : 차지하는 공간을 가진 상태(block)'로 바꿔라"는 뜻
    // display: block;은 요소를 화면에 보이게 만드는 가장 일반적인 설정
  }

</script>

</body>
</html>
