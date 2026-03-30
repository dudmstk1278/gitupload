package com.es.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserDAO {
    public static void showAllPeople(HttpServletRequest request) {
        // 1. 값 받기 or db쓸 준비
        // 껍데기 3종 세트 con, pstmt, rs
        // select 할 때 3개 다 필요

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String url = "jdbc:oracle:thin:@10.1.82.127:1521:XE";

        //클라우드
        String url2 = "jdbc:oracle:thin:@eg6skguj9kvbijiu_medium?TNS_ADMIN=C:/mzz/Wallet_EG6SKGUJ9KVBIJIU";

        String sql = "select * from name_age_test";

        try{
            con = DBManager.connect();
            System.out.println("connect success");
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();


            ArrayList<Human> humans = new ArrayList<>();
            Human human = null;
            while(rs.next()){
                human = new Human(rs.getString("n_name"), rs.getInt("n_age"));
                humans.add(human);
            }

            System.out.println(humans);
            request.setAttribute("humans", humans);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            DBManager.close(con, ps, rs);
        }

    }

    public static void addPeople(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement ps = null;

        try{
            String name = request.getParameter("n");
            String age = request.getParameter("a");

            con=DBManager.connect();
            System.out.println("connect success");
            ps = con.prepareStatement("insert into name_age_test values(?,?)");
            ps.setString(1, name);
            ps.setString(2, age);

            if(ps.executeUpdate() == 1){
                System.out.println("insert success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, ps, null);
        }
    }
}
