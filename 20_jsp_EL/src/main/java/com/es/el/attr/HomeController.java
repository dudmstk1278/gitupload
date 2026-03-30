package com.es.el.attr;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "attr",value = "/attr")
public class HomeController extends HttpServlet {
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// 모든 요청을 컨트롤러로!
		// 여기서 실행!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
		// GET 요청이 오면 입력 화면(input.html)을 띄워주고, 
		// POST 요청이 오면 모델에게 계산을 시킨 뒤 결과 화면(output2.jsp)을 띄워주는 완벽한 교통정리 역할
		
		request.getRequestDispatcher("attr/input.html").forward(request, response);
		// 사용자가 입력할 수 있는 첫 화면(View)을 보여줘라 라는 의미
		
		// getRequestDispatcher("input.html"): 서버 내부에 있는 input.html 파일을 찾아갈 준비를 합니다. 
		// (Dispatcher는 '배차원, 전달자'라는 뜻입니다.)
		// .forward(request, response): 찾아낸 input.html로 현재 사용자의 요청(request)과 응답 준비물(response)을 통째로 넘겨버립니다(전달합니다).
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. 값 받기
		// 2. 계산 - 모델에서!!! - 모델 클래스 만들어주기.
		Model.getExchange(request);
		// 복잡한 계산(비즈니스 로직)은 모델(Model, 별도 클래스)이 처리해라 라는 의미
		
		
		
		
		//지금까지 작업한 데이터(request)와 응답 준비물(response)을 모두 들고, 서버 내부에 있는 output.jsp 파일로 넘어가서 최종 화면을 사용자에게 보여줘라 라는 의미
		request.getRequestDispatcher("attr/output2.jsp").forward(request, response);
		// 계산이 다 끝났으니, 최종 결과 화면(View)을 사용자에게 보여줘라
		// 계산 결과가 담겨서 빵빵해진 request 주머니를 output2.jsp에게 넘겨줍니다.
	}

}
