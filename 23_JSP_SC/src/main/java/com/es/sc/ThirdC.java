package com.es.sc;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "ThirdC", value = "/third-c")
public class ThirdC extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Model.printSC(request);
        request.getRequestDispatcher("third.jsp").forward(request, response);

    }

    public void destroy() {
    }
}