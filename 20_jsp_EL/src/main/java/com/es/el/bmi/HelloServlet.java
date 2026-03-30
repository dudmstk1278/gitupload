package com.es.el.bmi;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name="bb",value = "/bmi")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.getRequestDispatcher("bmi/bmi.html").forward(request, response);

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        Model.calc(request);
        request.getRequestDispatcher("bmi/bmi.jsp").forward(request,response);
    }

    public void destroy() {
    }
}