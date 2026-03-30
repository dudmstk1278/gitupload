package com.es.web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ResM {
    public static void showAllRes(HttpServletRequest request) {

        // 값 받거나 디비 쓸 준비
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try{
            con = DBManager.connect();
            String sql = "select * from restaurant_test";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            ResVO resVO = null;
            ArrayList<ResVO> restaurants = new ArrayList<>();

            // 데이터베이스에서 조회한 데이터(SELECT 결과)를 자바 객체에 담아주는 역할을 합니다.
            while(rs.next()){
                resVO = new ResVO();
                resVO.setNo(rs.getInt("r_no"));
                resVO.setName(rs.getString("r_name"));
                resVO.setPlace(rs.getString("r_place"));
                resVO.setImg(rs.getString("r_img"));

                //while 끝나면 다 add된 상태
                restaurants.add(resVO);
            }

            request.setAttribute("restaurants", restaurants);

        }catch (Exception e){
            e.printStackTrace();

        } finally {
            DBManager.close(con,pstmt,rs);
        }
    }

    public static void addRes(HttpServletRequest request) {
        //값 / 디비

        String savePath = request.getSession().getServletContext().getRealPath("upload");
        System.out.println(savePath);

        Connection con = null;
        PreparedStatement pstmt = null;

        try{
            MultipartRequest mr = new MultipartRequest(request, savePath,
                1024*1024*20, "utf-8", new DefaultFileRenamePolicy());

            String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img");

            String sql = "insert into restaurant_test values(restaurant_test_seq.nextval, ?, ?, ?)";

            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, name);
            pstmt.setString(2, place);
            pstmt.setString(3, img);

            if(pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }

        } catch (Exception e){
            e.printStackTrace();
        } finally {
            DBManager.close(con,pstmt,null);
        }
    }

    public static void delRes(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try{
            con = DBManager.connect();
            String sql = "delete restaurant_test where r_no = ?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,request.getParameter("no"));

            if(pstmt.executeUpdate() == 1){
                System.out.println("delete success");
            }

        }catch (Exception e){
            e.printStackTrace();

        } finally {
            DBManager.close(con,pstmt,null);
        }
    }

    public static void upResName(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try{
            con = DBManager.connect();
            String sql = "update restaurant_test set r_name=? where r_no =?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,request.getParameter("n"));
            pstmt.setString(2,request.getParameter("pk"));
            //파라미터 이름 n, pk (인덱스에 있습니다.)

            if(pstmt.executeUpdate() == 1){
                System.out.println("update success");
            }

        }catch (Exception e){
            e.printStackTrace();

        } finally {
            DBManager.close(con,pstmt,null);
        }

    }
}
