package com.es.tag.format;

import com.es.tag.core.Menu;

import javax.servlet.http.HttpServletRequest;
import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.Date;

public class FormatM {
    public static void dateMaker(HttpServletRequest request) {

        int a = 123456789;
        double b = 0.4566;
        double c = 123123.456456;
        Date date = new Date();

        request.setAttribute("a", a);
        request.setAttribute("b", b);
        request.setAttribute("c", c);
        request.setAttribute("d", date);

        ArrayList<Menu> menus = new ArrayList<>();
        menus.add(new Menu("감자깡", 1000));
        menus.add(new Menu("꽃게랑", 2000));
        menus.add(new Menu("고래밥", 3000));
        request.setAttribute("menus", menus);


    }
}
