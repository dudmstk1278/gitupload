package com.es.board.movie;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/movie")
public class MovieC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        MovieDAO.MDAO.selectAllMovie(request);

        String p = request.getParameter("p");

        int page=1;
        if(p != null){
            page=Integer.parseInt(p);
        }

//        MovieDAO.selectAllMovie(request);
//        MovieDAO.paging(page, request);
        MovieDAO.MDAO.selectAllMovie(request);
        MovieDAO.MDAO.paging(page, request);
        // 싱글톤...?

        AccountDAO.ADAO.loginCheck(request);

        request.setAttribute("content", "jsp/movie/movie.jsp");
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