package com.es.board.review;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/review-del")
public class ReviewDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 삭제하는 일
        ReviewDAO.RDAO.delReview(request);

        // 어디로?
//        AccountDAO.ADAO.loginCheck(request);
        response.sendRedirect("review");


    }

    public void destroy() {
    }
}