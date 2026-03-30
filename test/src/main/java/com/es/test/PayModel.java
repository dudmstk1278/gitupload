package com.es.test;

import javax.servlet.http.HttpServletRequest;
public class PayModel {


    public static void calc(HttpServletRequest request) {
        String name = request.getParameter("pay");
        int peopleCnt = Integer.parseInt(request.getParameter("cnt"));
        int cost =  Integer.parseInt(request.getParameter("cost"));

        int percost = cost/peopleCnt;


        PayVO payVO = new PayVO(name, peopleCnt, cost, percost);

        request.setAttribute("pay", payVO);
    }
}
