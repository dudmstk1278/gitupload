package com.es.board.movie;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/detail-movie")
public class MovieDetailC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

       //클릭한 그거 하나 조회하는 일
        MovieDAO.MDAO.getMovie(request);

        AccountDAO.ADAO.loginCheck(request);

        // 어디로?
        request.setAttribute("content", "jsp/movie/movie_detail.jsp");
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       // 등록하는 일
        MovieDAO.MDAO.addMovie(request);

        // 어디로 갈까?
        response.sendRedirect("movie");
    }

    public void destroy() {
    }
}