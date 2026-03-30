package com.es.board.main;

import com.es.board.movie.MovieDTO;

import java.sql.*;

public class DBManager {

    public static Connection connect() throws SQLException {

            /*
                MovieDTO.test

                MovieDTO mdto = new MovieDTO();
                mdto.test2;
                mdto.getTest3();

                MovieDTO.test4();
                mdto.test5();
            */

        String url = "jdbc:oracle:thin:@10.1.82.127:1521:XE";

        //클라우드
        String url2 = "jdbc:oracle:thin:@eg6skguj9kvbijiu_medium?TNS_ADMIN=C:/mzz/Wallet_EG6SKGUJ9KVBIJIU";
        return DriverManager.getConnection(url, "c##es1004", "es1004");
    }

    public static void close(Connection con, PreparedStatement ps, ResultSet rs) {

        try{
            if (rs != null) {
                rs.close();
            }

            if (ps != null) {
            ps.close();
            }

            if (con != null) {
//            con.close();
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

}



