package com.es.board.review;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-add")
public class ReviewAddC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 게시글 추가하러.

        AccountDAO.ADAO.loginCheck(request);

        request.setAttribute("content", "jsp/review/review_add.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);


    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 등록하는 일
        ReviewDAO.RDAO.addReview(request);

        // 어디로? (먼저 로그인 체크) (전체 조회 일 필요)
//        ReviewDAO.RDAO.ShowAllReview(request);
//        AccountDAO.ADAO.loginCheck(request);
//
//        request.setAttribute("content", "jsp/review/review.jsp");
//        request.getRequestDispatcher("index.jsp").forward(request, response);
          response.sendRedirect("review");
    }


    public void destroy() {
    }
}