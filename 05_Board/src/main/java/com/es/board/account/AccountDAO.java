package com.es.board.account;

import com.es.board.main.DBManager;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    // 싱글톤 패턴
    public static final AccountDAO ADAO = new AccountDAO();
    // 생성자
    public AccountDAO() {
    }

    public boolean loginCheck(HttpServletRequest request){
        // 이 코드는 앞서 세션에 저장했던 정보를 다시 꺼내서 확인하는 과정,
        // 즉 "현재 이 사람이 로그인한 상태인가?"를 판별하기 위한 준비 단계
        // 1. 세션에서 "user"라는 이름으로 저장된 물건을 꺼냅니다.
        // 2. (AccountVO)를 통해 타입을 변환(캐스팅)하여 user 변수에 담습니다.
        //HttpSession hs = request.getSession();
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");

        if(user != null){
            request.setAttribute("loginPage", "jsp/account/loginOK.jsp");
            return true;
        } else{
            request.setAttribute("loginPage", "jsp/account/login.jsp");
            return false;
        }

    }

    public void login(HttpServletRequest request) {
        // 값 받기
        String id = request.getParameter("id");
        String pw = request.getParameter("pw");

        //db table 형성 (sql파일)

        // db 여기에 있는 계정이랑 비교
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from login_test where l_id = ?";

        try{
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, id);

            // 실행
            rs = pstmt.executeQuery();
            String msg = null;

            if(rs.next()){
                if((rs.getString("l_pw")).equals(pw)){
                    // 두 번째 pw는 유저가 입력한 pw임!
                    // String pw = request.getParameter("pw");
                    // 로그인 성공
                    msg = "로그인 성공";

                    AccountVO accountVO = new AccountVO();
                    accountVO.setId(rs.getString("l_id"));
                    accountVO.setPw(rs.getString("l_pw"));
                    accountVO.setName(rs.getString("l_name"));
                    //request.setAttribute("user", accountVO);
                    // 왜 여기에, 이때 객체 생성...?
                    /*
                    작성하신 코드에서 AccountVO 객체를 생성하고 데이터를 담아 request.setAttribute를 한 이유는,
                    "현재 로그인한 사용자의 정보를 다른 페이지에서도 사용하기 위해서"입니다.
                    단순히 msg = "로그인 성공"만 보내면, 다음 페이지(index.jsp나 home.jsp)에서는 로그인이 됐다는 사실만 알 뿐,
                    이 사람이 "홍길동"인지 "김철수"인지 알 방법이 없습니다.
                    사용 예시: 화면 상단에 "홍길동님, 환영합니다!"라고 이름을 띄우고 싶을 때 user.getName()을 사용합니다.
                    데이터베이스 결과값(ResultSet)을 그대로 전달하는 것은 보안상 좋지 않고, 연결이 끊기면 사용할 수도 없습니다.
                    그래서 VO(Value Object)라는 바구니에 데이터를 예쁘게 옮겨 담아서 전달하는 것입니다.
                     */

                    // 세션
                    HttpSession hs = request.getSession();
                    hs.setAttribute("user", accountVO);
                    hs.setMaxInactiveInterval(5 * 60);
                    /*
                    웹 브라우저가 닫히거나 연결이 끊겨도 "로그인 상태"를 유지하게 해주는 핵심 메커니즘
                    HttpSession hs = request.getSession();
                    의미: 클라이언트(브라우저)와 연결된 세션 객체를 생성하거나 기존에 있던 것을 가져옵니다.
                    hs.setAttribute("user", accountVO);
                    의미: 세션에 "user"라는 이름(Key)으로 accountVO 객체(Value)를 저장
                    hs.setMaxInactiveInterval(5);
                    의미: 세션의 유효 시간(초 단위)을 설정합니다. 여기서는 5초로 설정되어 있네요.
                    5초 동안 서버에 아무런 요청(클릭, 페이지 이동 등)이 없으면
                    서버는 "이 사용자가 나갔나 보네?" 하고 세션을 파기
                     */

                } else {
                    // 비번 오류
                    msg = "비번 에러";
                }

            } else {
                // 유저 없음
                msg = "유저 없음";
            }

            request.setAttribute("msg", msg);

        }catch(Exception e){
            e.printStackTrace();

        }finally{
            DBManager.close(con,pstmt,rs);
        }


    }

    public void logout(HttpServletRequest request) {
        //로그아웃하려면 세션을 죽이면 됨!
        HttpSession session = request.getSession();
        // 방법1 세션 초기화 session.invalidate(); - 이거는 사용하기 전에 더 고민해봅시다.
        // 세션에 다른 것을 넣었을 경우, 세션을 초기화할 때 다 사라짐
        // 방법2 user이라는 애트리뷰트 삭제 session.removeAttribute("user");
        // 방법3 user에 null 넣음 session.setAttribute("user", null);
        session.removeAttribute("user");

    }

    public boolean delUser(HttpServletRequest request) {
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        //오브젝트 클래스는 getId() 같은 것을 쓸 수 없으니 다운클래스? 해서 캐스팅 해준 것이다!!

        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "delete from login_test where l_id = ?";

        try{
            if(user.getPw().equals(request.getParameter("pw"))){


            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, user.getId());

            if(pstmt.executeUpdate() == 1){
                System.out.println("delete success");
                logout(request);
                return true;
                //성공하면 1리턴
            }
            } else{
                return false;
            }

        }catch(Exception e){
            e.printStackTrace();
        } finally{
            DBManager.close(con,pstmt,null);
        }

        return false;
    }

    public void editUser(HttpServletRequest request) {
        //오브젝트 클래스는 getId() 같은 것을 쓸 수 없으니 다운클래스? 해서 캐스팅 해준 것이다!!
        AccountVO user = (AccountVO) request.getSession().getAttribute("user");
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update login_test set l_pw = ?, l_name = ? where l_id = ?";

        try{
                con = DBManager.connect();
                pstmt = con.prepareStatement(sql);

                String name = request.getParameter("name");
                String pw = request.getParameter("pw");

                // 값 받기, 물음표 채우기
                pstmt.setString(1, pw);
                pstmt.setString(2, name);
                pstmt.setString(3, user.getId());

                if(pstmt.executeUpdate() == 1){
                    System.out.println("update success");
                    // 방법1. 로그인 했을 때 세션이 반영되니, 이때 다시 로그인해줘야 변경된 정보가 마이페이지에 뜸
                    //login(request);
                    // request에 id, pw가 있어야 로그인 가능

                    // 방법2. 세션 업데이트
                    user.setName(name);
                    user.setPw(pw);
                }

        }catch(Exception e){
            e.printStackTrace();
        } finally{
            DBManager.close(con,pstmt,null);
        }
    }
}


