package com.es.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 반환타입을 어레이리스트로 함
        request.setAttribute("members", MemberDAO.getAllMember());


        // 일 다 마치고 어디로 갈 것인가?
        request.getRequestDispatcher("member_list.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       // 등록하는 일을 모델에게 시킴
        MemberDAO.addMember(M.getMember(request));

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