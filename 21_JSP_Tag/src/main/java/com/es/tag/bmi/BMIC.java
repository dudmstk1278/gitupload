package com.es.tag.bmi;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "bb", value = "/bmi-menu")
public class BMIC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setAttribute("contentPage", "bmi/bmi_in.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        BmiModel.calc(request);
        request.getRequestDispatcher("bmi/bmi.jsp").forward(request, response);
    }

    public void destroy() {
    }
}