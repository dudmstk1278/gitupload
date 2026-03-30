package com.es.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/show")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 전체 조회 일 시키기
        ResM.showAllRes(request);

        // 그리고 어디로 보낼까?
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 등록하는 일 시키기
        ResM.addRes(request);

        // 그리고 어디로 보낼까?
        response.sendRedirect("show");
    }

    public void destroy() {
    }
}