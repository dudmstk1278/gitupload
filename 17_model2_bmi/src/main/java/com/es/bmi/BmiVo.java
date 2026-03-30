package com.es.bmi;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class BmiVo {
    private String name;
    private String height;
    private String weight;
    private String bmi;
    private String result;

}
