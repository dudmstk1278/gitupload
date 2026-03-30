package com.es.board.review;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-update")
public class ReviewUpdateC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 전체 조회하는 일
        ReviewDAO.RDAO.getReview(request);

        // 어디로?
        AccountDAO.ADAO.loginCheck(request);
        request.setAttribute("content", "jsp/review/review_update.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);


    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 수정하는 일
        // 이 부분이 실행되어야 사용자가 입력한 title과 txt가 DB에 저장
        ReviewDAO.RDAO.updateReview(request);
//
//        // 어디로?
//        AccountDAO.ADAO.loginCheck(request);
//        request.setAttribute("content", "jsp/review/review_detail.jsp");
//        request.getRequestDispatcher("index.jsp").forward(request, response);

        response.sendRedirect("review-detail?pk="+request.getParameter("no"));
//        로직의 실행 흐름 (Flow)
//        사용자 요청: 사용자가 수정 화면에서 '수정 완료' 버튼을 누르면 doPost가 실행됩니다.
//        데이터 처리: DB에 수정된 내용을 반영하는 updateReview(request)가 실행되어야 합니다.
//        재지시 (Redirect): 서버는 브라우저에게 응답으로 "HTTP 302" 상태코드와함께
//                          Location:review-detail?pk=10 같은 헤더를 보냅니다.
//        새로운 요청: 브라우저는 응답을 받자마자 주소창의 주소를 review-detail?pk=10으로 바꾸고,
//                   서버의 ReviewDetailC(상세보기 컨트롤러)를 GET 방식으로 새로 호출합니다.
//        화면 출력: 상세 페이지 컨트롤러가 DB에서 최신 정보를 다시 읽어와서 사용자에게 보여줍니다.

//        원래 response.sendRedirect("review-detail"); 이렇게만 했는데, 이번에 뒤에 pk 넣는 이유는
//                redirect가 파라미터 pk 값을 잃어버리기 때문!!!!

//        왜 forward가 아니라 sendRedirect를 쓰나요?
//        수정(Update), 삽입(Insert), 삭제(Delete) 작업 후에는 반드시
//        Redirect를 사용하는 것이 관례입니다 (Post-Redirect-Get 패턴).
//        중복 실행 방지: 만약 forward를 쓰면 브라우저의 주소창이 여전히 review-update에 머물러 있습니다.
//        이 상태에서 사용자가 새로고침(F5)을 누르면 방금 했던 수정 작업이 또 실행되어 버립니다.
//        데이터 정합성: Redirect를 통해 상세 페이지로 넘어가면,
//        브라우저가 아예 새로운 GET 요청을 보내기 때문에 새로고침을 해도 상세페이지만 다시 읽어올 뿐
//        DB 수정 작업이 중복 실행되지 않습니다.


    }

    public void destroy() {
    }
}