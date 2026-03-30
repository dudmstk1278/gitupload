package com.es.board.movie;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/edit")
public class MovieUpdateC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 그 영화 하나 정보
        MovieDAO.MDAO.getMovie(request);

        AccountDAO.ADAO.loginCheck(request);


        // 어디로?
        request.setAttribute("content", "jsp/movie/movie_edit.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 수정하는 일 수행
        MovieDAO.MDAO.upMovie2(request);

        AccountDAO.ADAO.loginCheck(request);

        // 어디로?
//        MovieDAO.getMovie(request);
//        request.setAttribute("content", "jsp/movie/movie_detail.jsp");
//        request.getRequestDispatcher("index.jsp").forward(request, response);
        //디테일c에도 있음

        // 사진 안나올 때2
        response.sendRedirect("detail-movie?no=" + request.getAttribute("noo"));
    }

    public void destroy() {
    }
}