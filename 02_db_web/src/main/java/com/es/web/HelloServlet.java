package com.es.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 어떤 일 할 것인가? 전체 조회하는 일을 할 것임
        // 모델!
        MemberDAO.getAllMember(request);
        // 리퀘스트에는 멤버스라는 이름의 어레이 리스트가 담겨 있음

        // 일 다 마치고 어디로 갈 것인가?
        request.getRequestDispatcher("member_list.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       // 3-1. 등록하는 일을 모델에게 시킴
        // 파라미터 n, a 있으니 리퀘스트 넣어준다
        MemberDAO.addMember(request);

       // 어디로 갈까?
//        MemberDAO.getAllMember(request);
//        request.getRequestDispatcher("member_list.jsp").forward(request, response);

        // 새로 고침해도 다시 생성되지 않음!
        // 리다이렉트는 response에 담겨 있음.
        response.sendRedirect("all");

    }

    public void destroy() {
    }
}