package com.es.board.movie;

import com.es.board.main.DBManager;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDAO {

    public static final MovieDAO MDAO = new MovieDAO();

    public MovieDAO() {

    }

    private ArrayList<MovieDTO> movies;
    // 왜 static...??????

    // 전체 조회하는 기능
    public  void selectAllMovie(HttpServletRequest request) {
        // 1. 값 받거나 DB 세팅
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from movie_test";
        MovieDTO dto = null;

        try{
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            rs =  pstmt.executeQuery(); // 실행하기

            // rs안에 전체 테이블이 담겨 있음.

            movies = new ArrayList<>();
            // ArrayList<MovieDTO> movies = new ArrayList<>(); -> 지역변수 movies
            // ArrayList: 데이터를 배열처럼 관리하지만, 크기가 고정되지 않고 자동으로 늘어나는 자료구조
            // <MovieDTO>: 제네릭(Generic). 이 리스트에는 오직 MovieDTO 타입의 객체만 담겠다는 '선언'

            while(rs.next()){
                dto = new MovieDTO();   // 객체 만들고
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_title"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
                movies.add(dto);
            }

            System.out.println(movies);
            request.setAttribute("movies", movies);

        }catch(Exception e){
            e.printStackTrace();

        }finally{
            DBManager.close(con, pstmt, rs);
        }
    }

    public  void addMovie(HttpServletRequest request) {
        // 1. 값 받거나 DB 세팅
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "insert into movie_test values(movie_test_seq.nextval,?,?,?,?)";
        MovieDTO dto = null;

//        String path = request.getServletContext().getRealPath("movieFile");
        String path = "C:\\es\\dbws_intellij\\upload\\movieFile";
        //웹앱의 무비파일 폴더

        try{
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(request, path,
                    1024*1024*20, "UTF-8", new DefaultFileRenamePolicy());

            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String fileName = mr.getFilesystemName("file");
            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(fileName);

            story = story.replace("\r\n", "<br>");

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, fileName);
            pstmt.setString(4, story);

            if(pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }


        }catch(Exception e){
            e.printStackTrace();

        }finally{
            DBManager.close(con, pstmt, null);
        }

    }

    public  void delMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;

        try{
            con = DBManager.connect();
            String sql = "delete movie_test where m_no = ?";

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

    public  void getMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from movie_test where m_no = ?";
        MovieDTO dto = null;

        try{
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1,request.getParameter("no"));

            rs =  pstmt.executeQuery(); // 실행하기

            // rs안에 전체 테이블이 담겨 있음.


           if(rs.next()){
                dto = new MovieDTO();   // 객체 만들고
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_title"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
            }

            System.out.println(dto);
            request.setAttribute("movie", dto);

        }catch(Exception e){
            e.printStackTrace();

        }finally{
            DBManager.close(con, pstmt, rs);
        }
    }

    public  void upMovie(HttpServletRequest request) {
        // 값을 받거나 db 세팅
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_story=? where m_no = ?";

        // 값 받기
        String title = request.getParameter("title");
        String actor = request.getParameter("actor");
        String story = request.getParameter("story");
        String no = request.getParameter("no");

        story = story.replace("\r\n", "<br>");

        // 값 받았으면 콘솔에 찍어봐야 한다.
        System.out.println(title);
        System.out.println(actor);
        System.out.println(story);
        System.out.println(no);

        try{
            con = DBManager.connect();

            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, story);
            pstmt.setString(4, no);

            if(pstmt.executeUpdate() == 1){
                System.out.println("update success");
            }

        }catch (Exception e){
            e.printStackTrace();

        } finally {
            DBManager.close(con,pstmt,null);
        }

    }

    public  void upMovie2(HttpServletRequest request) {
        // 1. 값 받거나 DB 세팅
        Connection con = null;
        PreparedStatement pstmt = null;

        String sql = "update movie_test set m_title=?, m_actor=?, m_story=?, m_img=? where m_no = ?";
        //db 컬럼보고 이름 적기!!
        MovieDTO dto = null;

//        String path = request.getServletContext().getRealPath("movieFile");
        String path = "C:\\es\\dbws_intellij\\upload\\movieFile";
        //웹앱의 무비파일 폴더

        try{
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            MultipartRequest mr = new MultipartRequest(request, path,
                    1024*1024*20, "UTF-8", new DefaultFileRenamePolicy());

            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String story = mr.getParameter("story");
            String newImg = mr.getFilesystemName("newImg");
            String no = mr.getParameter("no");
            String img = newImg;

            String oldImg = mr.getParameter("oldImg");
            if(newImg == null){
                img = oldImg;
            }

//            제공해주신 코드에서 no(영화 번호, m_no)가 필요한 이유는
//            한마디로 "어떤 영화를 수정하거나 삭제할지 명확하게 지목하기 위해서"입니다.

            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
//            System.out.println(fileName);

            story = story.replace("\r\n", "<br>");

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, story);
            pstmt.setString(4, img);
            pstmt.setString(5, no);

            // 수정한 직후 사진이 안 나올 때 1 -> 컨트롤러가기
            request.setAttribute("noo", no);

            if(pstmt.executeUpdate() == 1){
                System.out.println("edit success");
                if(newImg != null){
                    // 사진을 교체함
                    File f = new File(path + "/" + oldImg);
                    f.delete();
                }
            }


        }catch(Exception e){
            e.printStackTrace();

        }finally{
            DBManager.close(con, pstmt, null);
        }
    }

    public  void paging(int pageNum, HttpServletRequest request) {

        request.setAttribute("currentPage", pageNum);

        int total = movies.size();
        int cnt = 3;

        // 페이지수
        // int 총페이지수 = (int)Math.ceil((double) 총데이터순 / 한페이지당보여줄게수);
        int totalPage = (int)Math.ceil((double) total / cnt);
        request.setAttribute("totalPage", totalPage);

        // int 시작데이터번호2 = 총데이터수 - (한페이지당보여줄개수 * (페이지번호 - 1));
        // int 끝데이터번호2 = (페이지번호 == 총페이지수) ? -1 : 시작데이터번호2 - (한페이지당보여줄개수 + 1);
        int start = total - (cnt * (pageNum - 1));
        int end = (pageNum == totalPage) ? -1 : start - (cnt + 1);

        ArrayList<MovieDTO> items = new ArrayList<>();
        for(int i = start - 1 ; i > end; i--){
            items.add(movies.get(i));

        }

        request.setAttribute("movies", items);

    }

}

// 전역변수 (MovieDTO의 전역변수(private int no; 같은 애들))