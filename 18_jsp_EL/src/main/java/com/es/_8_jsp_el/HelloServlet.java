package com.es._8_jsp_el;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 일할 생각
        M.calc(request);

        // 어디로 보내줄까?
        request.getRequestDispatcher("output.jsp").forward(request, response);
    }

    public void destroy() {
    }
}