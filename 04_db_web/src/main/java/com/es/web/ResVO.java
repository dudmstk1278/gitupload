package com.es.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ResVO {
    // 결과에서 뭐쓸지? OR DB보고 쓰기
    private int no;
    private String name;
    private String place;
    private String img;
}
