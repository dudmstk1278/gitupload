package com.es.web;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDAO {
    public static ArrayList<MemberDTO> getAllMember() {

        //  1. 값을 받거나 db세팅하기 - 지금은 db세팅
        //  1-1. 트라이, 캐치, 파이널리
        //  1-2. 껍데기3개 초기화

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 1-4. sql 만들기
        String sql = "select * from member_test";

        try {
            // 1-3. 연결
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);
            // 1-5. rs 만들기
            rs = pstmt.executeQuery();

            //선언
            int no, age;
            String name;
            MemberDTO memberDTO = null;

            //2. 어래이 리스트 준비
            ArrayList<MemberDTO> members = new ArrayList<>();

            // 1-6. 커서 내리는 rs.next()를 조건문에 넣어 while 형성하기
            while (rs.next()) {
                // 1-7. 멤버디티오 클래스 만들어주기
                // 1-8. 값 가져오기
                no = rs.getInt(1);
                name = rs.getString("m_name");
                age = rs.getInt(3);

                // 1-9. 오버로딩 생성자를 통한 값 생성
//                    MemberDTO memberDTO = new MemberDTO(no, name, age);
                memberDTO = new MemberDTO(no, name, age);

                // 2-1. add
                members.add(memberDTO);
            }
            // 2-2. 잘 들어갔는지 확인 위해 콘솔에 찍어보기!
            System.out.println(members);
            return members;



        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            DBManager.close(conn, pstmt, rs);
            //디비메니저에서 여기서 닫는거 정리해놓음!!
        }

        return null;
    }

    public static void addMember(MemberDTO member) {
        // 값 받거나 디비 세팅
        Connection conn = null;
        PreparedStatement pstmt = null;

        String sql = "insert into member_test values (member_test_seq.nextval, ?,?)";

        try {
            //한글 처리
//            request.setCharacterEncoding("UTF-8");

            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            //물음표 채움
            String name = member.getName();
//            String age = member.getAge() + "";
            int age = member.getAge();
            pstmt.setString(1, name);
            pstmt.setInt(2, age);

            //executeUpdate는 인트를 돌려줌. 정상수행되면 1을 돌려줌.
            if(pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            DBManager.close(conn, pstmt, null);
            //rs 안쓰니가 널로!
        }
    }

    public static void delMember(MemberDTO member) {
        // 값 받거나 db 세팅
        Connection conn = null;
        PreparedStatement pstmt = null;

        String sql = "delete member_test where m_no = ?";

        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            //물음표 채움
            int no = member.getNo();
            pstmt.setInt(1, no);


            //executeUpdate는 인트를 돌려줌. 정상수행되면 1을 돌려줌.
            if(pstmt.executeUpdate() == 1){
                System.out.println("del success");
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            DBManager.close(conn, pstmt, null);
            //rs 안쓰니가 널로!
        }

    }

    public static void updateMemberName(MemberDTO member) {
        // 1. 값 받거나 db 세팅
        Connection conn = null;
        PreparedStatement pstmt = null;

        String sql = "update member_test set m_name = ? where m_no = ?";

        try {
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            //물음표 채움
            int no = member.getNo();
            String name = member.getName();

            pstmt.setString(1, name);
            pstmt.setInt(2, no);

            //executeUpdate는 인트를 돌려줌. 정상수행되면 1을 돌려줌.
            if(pstmt.executeUpdate() == 1){
                System.out.println("name update success");
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            DBManager.close(conn, pstmt, null);
            //rs 안쓰니가 널로!
        }
    }
}