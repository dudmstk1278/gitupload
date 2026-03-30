package com.es.sc;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

  /*

        parameter - V에서 만든 값(HTML, JSP, GET 요청 만든 문자열, form -> input name)
            파라미터의 자료형 - String, String[]
            request에 실려서 전송됨.
            "파라미터란, 사용자가 보는 화면(View: HTML, JSP)에서 입력하거나 발생시킨 데이터로,
            URL의 형태(GET 방식)나 입력 폼(form의 input name)을 통해 서버로 전달되는 값(데이터)입니다."

            파라미터는 서버(Controller나 Model)에서 스스로 만들어낸 데이터가 아니라,
            HTML이나 JSP로 만들어진 웹 페이지 화면에서 사용자의 행동에 의해 생성된 값을 뜻합니다.
            (예: 로그인 화면에서 사용자가 타이핑한 아이디와 비밀번호)

            웹 브라우저가 서버에 데이터를 보낼 때 'GET 방식'을 사용하면,
            데이터가 URL 뒤에 문자열 형태로 주렁주렁 매달려서 갑니다.
            예시: www.example.com/search?keyword=코딩&page=1
            여기서 ? 뒤에 있는 keyword=코딩과 page=1이
            바로 GET 요청으로 만들어진 문자열이며, 여기서 keyword와 page가 파라미터입니다.

            GET 요청은 도대체 '어떻게' 일어났을까요?
            첫째, <a> 태그로 만들어진 '링크'를 클릭했을 때
            둘째, <form> 태그의 전송 방식이 GET일 때
                <form action="/search" method="GET">
                    <input type="text" name="keyword">
                    <button type="submit">검색</button>
                </form>
            셋째, 주소창에 직접 URL을 입력하고 엔터를 쳤을 때
            사용자가 직접 브라우저 맨 위 주소창에
            www.example.com/search?keyword=코딩&page=1 이라고 타이핑하고
            엔터를 쳐도 똑같이 GET 요청이 발생합니다.

            회원가입이나 로그인을 할 때 HTML의 <form> 태그를 사용하죠?
            이 폼 안에는 글자를 입력하는 <input> 태그가 있습니다.
            서버는 사용자가 입력한 여러 값 중 어떤 것이 아이디이고
            어떤 것이 비밀번호인지 구분해야 하는데, 이때 기준이 되는 것이 input 태그의 name 속성

            서버(Java/Spring)에서는 이 값을 request.getParameter()을 사용해서 꺼낸다.

            화면(V)에서 링크 클릭이나 폼 전송을 통해 데이터를 URL에 매달아 보내면(GET 요청),
            서버의 자바 컨트롤러(C)에서는 request.getParameter()나 @RequestParam을 사용해
            그 데이터를 쏙 뽑아서 사용하게 됩니다.

            *값 읽을 때
                java로 쓸 때 : request.getParameter("파라미터 이름")
                EL로 쓸 때 : ${param.파라미터 이름}

        Attribute - Model에서 java에서 만든 값.
            형 - Object (다 됨.)
            request에 실려서 전송됨.

              *값 읽을 때
                java로 쓸 때 : request.getAttribute("이름")
                EL로 쓸 때 : ${이름}

        */



public class Model {

public static void printSC(HttpServletRequest request){
    /*
        session.attr - java(M,C) - 서버~~~~클라이언트 연결상태에 담김.
            // object / 시간제한 (기본 30분)
            "세션(Session)이란, 원래는 한 번 요청과 응답이 끝나면 남남이 되어버리는 서버와 클라이언트가
            '계속 연결되어 있는 것처럼' 상태를 유지하기 위해
            서버 측(Java Controller, Model)에서 부여하고 저장하는 데이터(Attribute)입니다."

            *값 읽을 때
                java : request.getSession().getAttribute("이름")
                el : ${이름} / ${sessionScope.이름}

                기본적으로 웹(HTTP)은 클라이언트(브라우저)가 질문(요청)하고 서버가 대답(응답)하면,
                그 즉시 기억을 지우고 연결을 끊어버립니다.
                * 세션의 역할: 연결이 끊겨도 "아, 방금 전 그 사용자가 또 왔구나!" 하고
                서버가 알아채기 위해 만들어낸 개념이 세션입니다.
                클라이언트와 서버 사이의 연결 상태(예: 로그인 유지, 장바구니 담기 등)를 유지하기 위해 사용됩니다.

                session.attr은 Java 웹 프로그래밍에서 세션에 데이터를 저장하고 꺼내 쓰는 속성(Attribute)을 의미합니다.
                (실제 Java 코드에서는 setAttribute, getAttribute라는 메서드를 사용합니다.)

                사용자가 로그인을 성공하면 서버는 "이 사람은 로그인된 회원임"이라는 정보를
                session.setAttribute("loginUser", "apple123")처럼 세션이라는
                개인 사물함에 이름표(attr)를 붙여서 넣어둡니다.
                그러면 페이지를 이동해도 서버가 이 사물함을 열어보고 "아, apple123님이구나!" 하고 기억

                앞서 파라미터는 화면인 V(View - HTML, JSP)에서 만들어진다고 했죠?
                반면 세션 데이터는 사용자가 직접 만드는 것이 아니라,
                서버 측의 Java 코드인 C(Controller)나 M(Model)에서
                비즈니스 로직(예: 비밀번호가 맞는지 확인)을 거친 후 서버가 직접 생성하고 관리

    */

//      HttpSession hs = request.getSession();
//        request.getSession().getAttribute("c");
        Object session = request.getSession().getAttribute("c");
        System.out.println(session);


        /*
        cookie - 세션과 마찬가지로 java에서 만든 값

            값 읽을 때
            el로 읽을 때 : ${cookie.쿠키이름.value}
            java :
         */

       Cookie[] cookies =  request.getCookies();
       for (Cookie cookie : cookies) {
           System.out.println(cookie.getName());
           if(cookie.getName().equals("d")){
               System.out.println(cookie.getValue());
           }
       }
}


    public static void make(HttpServletRequest request, HttpServletResponse response) {
        String bbb = "zzz";
        request.setAttribute("b", bbb);

        request.getParameter("a");

        //param, attr
            // 특성: third에서 못씀.

        // sesseion, cookie

        String ccc = "세션~~~!";
        HttpSession hs = request.getSession();
        hs.setAttribute("c", ccc);
        hs.setMaxInactiveInterval(10);  //10초

        // 서버와 클라이언트 연결상태가 중요하다.
        // 이 둘의 연결만 살아있으면 사이트 어디에서든 사용 가능하다.
        // 연결이 끊어지면 못쓰는데, 이는 서버의 접속을 종료했거나 브라우저를 다 닫은 것이다.
        // 세션의 유지시간은 기본 30분

        // 유지시간 이내에 '요청' 등이 일어나지 않으면 죽음
        // 시간 내에 '요청' 등 작업을 하면 갱신됨 (유지시간 초기화)

        //cookie
        // 사용자 컴퓨터에 파일 형태로 저장됨.
        // 브라우저를 종료해도, 서버와의 접속을 끊어도, 컴퓨터 재부팅을 해도 살아있음.
        // 시간제한 걸 수 있음.

        String ddd = "쿠키~~";
        Cookie coo = new Cookie("d", ddd);

        coo.setMaxAge(5 * 60); //5분
        response.addCookie(coo);



    }
}
