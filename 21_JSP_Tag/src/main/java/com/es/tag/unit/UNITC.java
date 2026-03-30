package com.es.tag.unit;

import com.es.tag.bmi.BmiModel;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "uu", value = "/unit")
public class UNITC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setAttribute("contentPage", "unit/unit_in.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);

    }


    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        UnitModel.calc(request);
//        request.getRequestDispatcher("unit/unit_out.jsp").forward(request, response);
        request.setAttribute("contentPage", "unit/unit_out.jsp");
        request.getRequestDispatcher("main.jsp").forward(request, response);
    }

    public void destroy() {
    }
}