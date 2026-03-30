package com.es.board.review;

import com.es.board.main.DBManager;
import com.es.board.movie.MovieDTO;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ReviewDAO {

    // 잘 모르겠어여...
    public static final ReviewDAO RDAO = new ReviewDAO();

    public Connection con = null;
    private ReviewDAO() {
        try{
            con = DBManager.connect();
        } catch(Exception e){
            throw new RuntimeException(e);
        }
    }
    // 잘 모르겠어여...
    // DBManager에서 - con close 주석처리!

    public ArrayList<ReviewVO> ShowAllReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try{
//            con = DBManager.connect();
            pstmt = con.prepareStatement("select * from review_test order by r_date");
            rs = pstmt.executeQuery();

            ReviewVO reviewVO = null;

            ArrayList<ReviewVO> reviews = new ArrayList<>();


            while(rs.next()){
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");

                reviewVO = new ReviewVO();
                reviewVO.setNo(no);
                reviewVO.setTitle(title);
                reviewVO.setTxt(txt);
                reviewVO.setDate(date);
                reviews.add(reviewVO);
            }

            return reviews;
//            request.setAttribute("reviews", reviews);

        } catch (Exception e){
            e.printStackTrace();
        } finally{
            DBManager.close(con, pstmt, rs);
        }
        return null;
    }

    public void addReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "insert into review_test values(" + "review_test_seq.nextval,?,?,sysdate)";

        try{
//            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            request.setCharacterEncoding("UTF-8");

            pstmt.setString(1, request.getParameter("title"));
            pstmt.setString(2, request.getParameter("txt"));
            // 인풋 확인하기!!!!!!!!!!!!

            if(pstmt.executeUpdate() == 1){
                System.out.println("add review success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally{
            DBManager.close(con, pstmt, null);
        }
    }

    public void getReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from review_test where r_no=?";

        try{
//            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("pk"));

            // 채워주고 실행!
            rs = pstmt.executeQuery();

            ReviewVO reviewVO = null;

            if(rs.next()){
                int no = rs.getInt("r_no");
                String title = rs.getString("r_title");
                String txt = rs.getString("r_txt");
                Date date = rs.getDate("r_date");

                reviewVO = new ReviewVO();
                reviewVO.setNo(no);
                reviewVO.setTitle(title);
                reviewVO.setTxt(txt);
                reviewVO.setDate(date);
            }

            request.setAttribute("review", reviewVO);

        } catch (Exception e){
            e.printStackTrace();
        } finally{
            DBManager.close(con, pstmt, rs);
        }

    }

    public void updateReview(HttpServletRequest request) {
//        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update review_test set r_title=?, r_txt=? where r_no=?";
        // sql 문에 업데이트 한 날짜 추가하고 싶으면 r_date=sysdate 이거 추가하면 됨

        try{
            // 한글 처리는 데이터를 읽기(getParameter) 전에 수행
            // 한글 처리
            request.setCharacterEncoding("UTF-8");

//            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, request.getParameter("title"));
            pstmt.setString(2, request.getParameter("txt"));
            pstmt.setString(3, request.getParameter("no"));
            // jsp의 인풋 확인하기!!!!!!!!!!!!

            if(pstmt.executeUpdate() == 1){
                System.out.println("update review success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally{
            DBManager.close(con, pstmt, null);
        }
    }

    public void delReview(HttpServletRequest request) {

//        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "delete review_test where r_no=?";

        try{
//            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, request.getParameter("no"));
            // jsp의 인풋 확인하기!!!!!!!!!!!!

            if(pstmt.executeUpdate() == 1){
                System.out.println("delete review success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally{
            DBManager.close(con, pstmt, null);
        }
    }

    public void paging(int pageNum, HttpServletRequest request) {
        request.setAttribute("currentPage", pageNum);
        ArrayList<ReviewVO> reviews = ShowAllReview(request);
        int total = reviews.size();
        int cnt = 3;

        // 페이지수
        int totalPage = (int) Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        int start = total - (cnt * (pageNum - 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<ReviewVO> items = new ArrayList<>();
        for (int i = start - 1; i > end; i--) {
            items.add(reviews.get(i));
        }

        request.setAttribute("reviews", items);


    }
}
