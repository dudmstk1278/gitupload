package com.es.unit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UnitVO {
    // 값들을 가지고 있는 객체(VALUE OBJECT)
    private double num;
    private String unit;
    private String colorC;
    private String result;
    private String convertedUnit;
    //컨트롤러 변수명과 똑같을 필요x
}
