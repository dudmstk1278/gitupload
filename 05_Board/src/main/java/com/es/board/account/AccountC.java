package com.es.board.account;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/user-login")
public class AccountC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //로그아웃하는 일
        // AccountDAO.logout(request); - static 있을 때 접근방법
        AccountDAO.ADAO.logout(request);

        // 어디로?
        response.sendRedirect("hello-servlet");

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 로그인 하는일
        AccountDAO.ADAO.login(request);

        AccountDAO.ADAO.loginCheck(request); // 수정함
        // MovieC 컨트롤러에서 AccountDAO.loginCheck(request);를 호출한 이유는
        // "영화를 보러 온 이 사람이 현재 로그인 상태인지 확인하고, 그 정보를 화면(JSP)에 전달하기 위해서"입니다.

        // 어디로 갈거야? index.jsp로
        // include 당하는 content
        request.setAttribute("content", "home.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    public void destroy() {
    }
}