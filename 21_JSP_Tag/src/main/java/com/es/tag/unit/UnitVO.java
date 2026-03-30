package com.es.tag.unit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UnitVO {
    private double num;
    private String unit;
    private String result2;
    private String convertUnit;

}
