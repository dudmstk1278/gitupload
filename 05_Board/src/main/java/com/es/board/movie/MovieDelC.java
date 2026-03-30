package com.es.board.movie;

import com.es.board.account.AccountDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/delMovie")
public class MovieDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {


        MovieDAO.MDAO.delMovie(request);

        AccountDAO.ADAO.loginCheck(request);

        response.sendRedirect("movie");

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