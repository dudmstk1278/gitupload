package com.es.el.pay;

import javax.servlet.http.HttpServletRequest;

public class Model {

	public static void calc(HttpServletRequest request) {
		
		// 1. 값 받기
		int earn = Integer.parseInt(request.getParameter("earn"));	
		int spend = Integer.parseInt(request.getParameter("spend"));	
		
		System.out.println(earn);
		System.out.println(spend);
		
		int remain = earn - spend;
		
		// 결과에서 무엇을 쓸 것인가?
			// earn, spend, remain
		
		// 뭉쳐서 보내자(객체)
		Result r = new Result(earn, spend, remain);
		request.setAttribute("rr", r);
		
		
	}

}
