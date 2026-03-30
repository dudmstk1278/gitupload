package com.es.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Human {
    // 결과에서 뭘 쓸지 생각하기 or db 보고 쓰기

    private String name;
    private int age;

}
