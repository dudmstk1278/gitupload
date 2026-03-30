package com.es.el.pay;
import com.es.el.pay.Model;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/pay")
public class HC extends HttpServlet {
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 인풋 보여주기.
		request.getRequestDispatcher("pay/input.html").forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 입력하면 여기로 온다.
		// 계산은 모델이. 값 받기 위해 리퀘스트.
		Model.calc(request);
		request.getRequestDispatcher("pay/output.jsp").forward(request, response);
	}

}
