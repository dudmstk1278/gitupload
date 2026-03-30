package com.es.board.account;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/user-edit")
public class AccountEditC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // onclick해서 get으로 날라왔을 때

        // 3. 이것을 같이 수행해야 한다!
       // AccountDAO.loginCheck(request);

        // 2. 그 전에 content
        //request.setAttribute("content", "jsp/account/edit.jsp");

        // 4. 세션 살아있을 때만 가능
        if(AccountDAO.ADAO.loginCheck(request)){
            request.setAttribute("content", "jsp/account/edit.jsp");
        } else {
            request.setAttribute("content", "home.jsp");
        }

        // 1. 수정하는 곳으로 보내기
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 5. 수정하는 일(세션이 살아있을 때 일을 해야 함)
        if(AccountDAO.ADAO.loginCheck(request)){
        AccountDAO.ADAO.editUser(request);
        }

        // 어디로 갈까?
        //request.setAttribute("content", "jsp/account/mypage.jsp");
        // 의미: request 객체에 데이터를 담는다
        // "content" → 키 (이름표)
        // "jsp/account/mypage.jsp" → 값
        // 왜 쓰냐? 다른 JSP에서 꺼내 쓰려고 jsp:include page="${content}"

        //request.getRequestDispatcher("index.jsp").forward(request, response);
        // request에 담은 데이터를 index.jsp로 넘긴다

        // 이 두 줄은 같이 이렇게 동작합니다:
        // 1. "content"에 "mypage.jsp" 저장
        // 2. index.jsp로 이동
        // 3. index.jsp에서 ${content}를 꺼내서 include

        response.sendRedirect("user-info");
        // 브라우저가 /user-info로 새 요청 보냄
        // @WebServlet("/user-info")이게 실행됨 - doGet 실행 - 여기서
        //로그인 체크, content 설정, forward 해줌.

    }

    public void destroy() {
    }
}