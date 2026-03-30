<%@ page import="com.es.el.attr.Result" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
		//모델에서 이미 계산 처리함 - 따라서 여기에서는 값만 써주면 됨
		
		Result r = (Result) request.getAttribute("rr");
	
	// request.getAttribute("rr") : 바구니에서 'rr' 물건 꺼내기
		// Model 클래스에서 request.setAttribute("rr", r); 코드를 사용해 request라는 배달 바구니에 물건을 담음
		// 컨트롤러의 forward를 타고 이 output2.jsp 화면까지 도착
		// .getAttribute("rr")을 써서, "rr"이라는 이름표가 붙은 물건(Value)을 꺼내는 작업
	// (Result) : 형변환 (Casting, 캐스팅)	
	// Result r : r이라는 변수 이름표를 붙여서 저장
	
	%>
	
	<h1>계산 결과222222222222222222</h1>
	
	<div>
	<div>상품 가격 : <%= r.getPrice() %></div>
	<div>지불한 돈 : <%= r.getMoney() %></div>
	<div>잔돈 : <%=r.getEx() %></div>
	<div>멘트 : <%=r.getSay() %></div>
	</div>
	<!-- r 상자야, 네가 가진 데이터 중에서 상품 가격(price) 좀 꺼내줘 라는 의미! -->
	
	<hr>
	<%= request.getParameter("p") %> <br>
	<%= request.getParameter("m") %>
	
	<hr>
	<!--
		1. 돈이 모자를때만 버튼이 나오게 
		[얼마모자른데요??] 버튼을 누르면 output3.jsp에서 모자른 금액 안내
		상품이 10000원 내가 5000원 - 5000원이 모자라요~
	  -->

		

	
	<%
		if(r.getMoney() < r.getPrice()){
			int howmuch = r.getPrice() - r.getMoney();
			
		%>
		<a href="output3.jsp?howmuch=<%=howmuch%>">
			<button>얼마 모자른데요??</button>	
		</a>
		
		<!-- output3.jsp : 목적지 설정 -->
		<!-- ? : 물음표 (데이터 전송의 시작 알림) -->
		<!-- 주소는 여기까지고, 지금부터 내가 너한테 전달할 데이터(파라미터)를 뒤에 붙여서 보낼게! 라고 알려주는 신호탄 역할 -->
		<!-- howmuch= : 데이터의 이름표 -->
		<!-- 나중에 output3.jsp에서 request.getParameter("howmuch")라고 적어서 이 값을 꺼내게 됩니다. -->
		<!-- <%=howmuch%> : 실제 전달할 값 (Value) -->
		<!-- int howmuch = r.getPrice() - r.getMoney(); 자바 코드로 계산해 둔 '모자란 금액' 변수 -->
		
			
		<a href="output3.jsp?howmuch=<%=r.getEx() * -1 %>">
			<button>얼마 모자른데요??</button>	
		</a>	
		
		<a href="output3.jsp?howmuch=<%=r.getPrice() - r.getMoney()%>">
			<button>얼마 모자른데요??</button>	
		</a>	
		
		<button onclick="location.href='output3.jsp?howmuch=<%=r.getEx() * -1 %>'">얼마 모자라요??</button>
		
		<form action="attr/output3.jsp">
			<input name="howmuch" value="<%=r.getEx() * -1 %>" type="hidden">
			<button>얼마요??</button>
		</form>
	<% } %>
	
	<hr>
	<hr>
	
	<form action="EXController">
		<input name="howmuch" value="<%=r.getEx() * -1 %>" type="hidden">
		<button>얼마요??</button>
	</form>
	
	<form action="EXController" method="post">
		<input name="asd" value="<%=r.getEx() * -1 %>">
		<button>얼마요??(데이터 이미 완성)</button>
	</form>
	
	<form action="EXController" method="post">
		<input name="asd" value="<%=r.getEx()%>">
		<button>얼마요??(데이터 미완성)</button>
	</form>

	<a href="/EL_war_exploded" >돌아가기</a>
</body>
</html>