package com.es.board.movie;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class MovieDTO {
    // 결과에서 무엇을 쓸 것인가? - 테이블 들여다보기
    // 얘가 클래스의 멤버변수
    private int no;
    private String title;
    private String actor;
    private String img;
    private String story;

    /*
    static 변수
    public static String test;

    instance 변수 -> new 필요
    public String test2;
    private String test3;

    public static void test4(){}

    public void test5(){};
    */
}

