package com.es.el.attr;

import javax.servlet.http.HttpServletRequest;

public class Model {
	
	public static void getExchange(HttpServletRequest request) {
		
		//계산
		
		int price = Integer.parseInt(request.getParameter("p"));
		int money = Integer.parseInt(request.getParameter("m"));
		
		int ex = money - price;
		
		String say = "잔돈 여기 있습니다~~";
		
		if (price == money) {
			 say = "감사합니다";
		} else if (price > money) {
			 say = "돈 모자른데요...? -_-?";
			 ex = price - money;
		} 
		
		// 결과 페이지에서 뭘 쓸지 생각하기!
		// price, money, ex, say
		
		
		// 처리한 데이터를 뷰(화면)로 전달하기 위해, 요청(request)이라는 바구니에 데이터를 담는 작업
//		request.setAttribute("price", price);
//		request.setAttribute("money", money);
//		request.setAttribute("ex", ex);
//		request.setAttribute("say", say);
		
		// 위에처럼 필요한 것들을 따로 실어서 보내도 되는데,
		// 그걸 한데 뭉쳐서 보내자 (객체)
		// result는 클래스임. - 실제 데이터를 담은 포장상자 역할.
		Result r = new Result(price, money, ex, say);
		request.setAttribute("rr", r);
		// 포장된 상자를 request라는 배달 바구니에 담고, 그 상자에 "rr"이라는 이름표를 붙여라 라는 의미.
		// .setAttribute(...): request 바구니 안에 물건을 집어넣는 명령
		// "rr" : 이름표
		
		
	}
	
	public static void makeValue(HttpServletRequest request) {
		int asd = Integer.parseInt(request.getParameter("asd"));
		asd *= -1;
		request.setAttribute("asdasd", asd);
	}

}
