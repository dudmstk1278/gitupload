package com.es.board.account;

import com.es.board.movie.MovieDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/user-delete")
public class AccountDelC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        // 삭제하는 일
        AccountDAO.ADAO.delUser(request);

        // 어디로?
        response.sendRedirect("user-login");

    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //DAO에서 성공하면 트루 리턴 (함수에 public static boolean해서 true/false 리턴해줘야 함)
        if(AccountDAO.ADAO.delUser(request)){
        //삭제 성공시 어디로?
        response.sendRedirect("user-login");
        } else {
        // 삭제 실패시 어디로?
        response.sendRedirect("user-info");
        }

    }

    public void destroy() {
    }
}