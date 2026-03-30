package com.es.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

// 알트 인설트 - 생성자, 게터와 세터 생성 단축키

public class MemberDTO {
    // 결과에서 뭐쓸지 생각하라
    // 또는 DB보고 따라써라

    private int no;
    private String name;
    private int age;


}
