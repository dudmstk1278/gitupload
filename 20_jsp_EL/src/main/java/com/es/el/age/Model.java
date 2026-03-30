package com.es.el.age;


import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;

public class Model {


    public static void calcAge(HttpServletRequest request) {
        // 1. 값 받기
        int birth = Integer.parseInt(request.getParameter("birth"));

        // 방법1
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy");
        String year = sdf.format(date);
            //스트링이니까 사용하려면 인트로 만들어줘야 함!

        // 방법2
        int year2 = LocalDate.now().getYear();

        // 한국나이
        int age = year2 - birth + 1;

        // 결과에서 무엇을 쓸 것인가?
            // 년생, 나이 보여줄 것이다.
            // 2개를 품고 있는 객체를 만들어줘야 한다.
        Bean b = new Bean();
        b.setAge(birth);
        b.setAge(age);

        System.out.println(b);
        Bean b1 = new Bean(birth, age);

        request.setAttribute("bean", b1);

    }
}
