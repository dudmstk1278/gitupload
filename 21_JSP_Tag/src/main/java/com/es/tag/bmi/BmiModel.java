package com.es.tag.bmi;

import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;
import com.oreilly.servlet.MultipartRequest;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

public class BmiModel {
    public static void calc(HttpServletRequest request) throws IOException {

        String path = request.getServletContext().getRealPath("imgFile");
        // target에 imgFile에 업로드!
        System.out.println(path);

        MultipartRequest mr = new MultipartRequest(request, path,
                1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy()
        );

        String name = mr.getParameter("name");
        double length = Double.parseDouble(mr.getParameter("length"));
        double weight = Double.parseDouble(mr.getParameter("weight"));
        double value = 0;
        String result = null;
        String imgF = mr.getFilesystemName("imgFile");


        value = weight / ((length / 100) * (length / 100));

        if (value < 18.5) {
            result = "저체중";
        } else if (value < 23) {
            result = "정상";
        } else if (value < 25) {
            result = "과체중";
        } else if (value < 30) {
            result = "경도 비만";
        } else if (value < 35) {
            result = "중도 비만";
        } else {
            result = "고도 비만";
        }


        Bean b = new Bean(name, length, weight, value, result, path, imgF);
        request.setAttribute("bean", b);


    }
}
