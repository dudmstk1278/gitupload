package com.es.tag.core;


import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "CoreC", value = "/core")
public class CoreC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setAttribute("content", "core/core.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    CoreM.work(request);

    request.setAttribute("content", "core/core_result.jsp");
    request.getRequestDispatcher("main.jsp").forward(request, response);

    }

    public void destroy() {
    }
}