package com.es.bmi;

import javax.servlet.http.HttpServletRequest;
import java.text.DecimalFormat;

public class BmiModel {
    public static void calc(HttpServletRequest request) {
        String name = request.getParameter("name");
        double height = Double.parseDouble(request.getParameter("height"));
        double weight = Double.parseDouble(request.getParameter("weight"));


        double bmi = weight / ((height / 100) * (height / 100));
        String result = "";

        if (bmi < 18.5) {
            result = "저체중";
        } else if (bmi <= 22.9) {
            result = "정상";
        } else if (bmi <= 24.9) {
            result = "비만전단계";
        } else if (bmi <= 29.9) {
            result = "1단계 비만";
        } else if (bmi <= 34.9) {
            result = "2단계 비만";
        } else if (bmi >= 35) {
            result = "3단계 비만";
        }

//        String formatBmi = String.format("%.1f", bmi); 이미 Devimal에서 함!

        DecimalFormat df = new DecimalFormat("###.#");
        String formatHeight = df.format(height);
        String formatWeight = df.format(weight);


        String formatBmi = df.format(bmi);

//        double hh = Double.parseDouble(FormatHeight);
//        double ww = Double.parseDouble(FormatWeight);
//        double bmi2 = Double.parseDouble(FormatBmi);

        BmiVo bmiVo = new BmiVo(name, formatHeight, formatWeight, formatBmi, result);

        request.setAttribute("bmiVo", bmiVo);

    }
}
