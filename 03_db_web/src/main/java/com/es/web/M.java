package com.es.web;

import javax.servlet.http.HttpServletRequest;

public class M {

    //파라미터 값으로 member 객체를 생성해주는 기능.
    public static MemberDTO getMember(HttpServletRequest request){
        String no = request.getParameter("num");
        String name = request.getParameter("n");
        String age = request.getParameter("a");

        int no2 = 0;
        int age2 = 0;

        if(no != null){
            no2 = Integer.parseInt(no);
            //null은 인티저 못함
        }

        if(age != null){
            age2 = Integer.parseInt(age);
        }

        MemberDTO member = new MemberDTO(no2, name, age2);
        return member;
    }

}
