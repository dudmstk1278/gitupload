package com.es._8_jsp_el;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {
    public static void calc(HttpServletRequest request) {

        String name = request.getParameter("n");
        double mid = Double.parseDouble(request.getParameter("m"));
        double last = Double.parseDouble(request.getParameter("f"));

        System.out.println(name);
        System.out.println(mid);
        System.out.println(last);

        double avg = (mid + last) / 2;

        String grade = "F";
        if (avg >= 90) {
            grade = "A";
        } else if (avg >= 80) {
            grade = "B";
        } else if (avg >= 70) {
            grade = "C";
        }

        Student student = new Student();
        student.setName(name);
        student.setMid(mid);
        student.setLast(last);
        student.setGrade(grade);
        student.setAvg(avg);

        System.out.println(student);
        request.setAttribute("student", student);
        // 무엇인가를 담을 수 있는 메서드 = attribute

        request.setAttribute("a", "asdasd");
        request.setAttribute("b", 12);

        int[] ar = {3, 6, 9};
        request.setAttribute("c", ar);

        Student[] ss = new Student[2];
//       Student 객체(학생 데이터)를 딱 2개 담을 수 있는 '빈 공간(배열)'을 준비하고, 그 공간의 이름을 ss라고 부르겠다는 의미
        ss[0] = new Student();
//        새로운 학생(Student) 객체를 하나 만들어서, 배열의 첫 번째 칸에 넣어라 라는 의미

        Student s1 = new Student();
//        Student(학생) 설계도를 보고 메모리에 진짜 학생을 한 명 만든 다음, 그 학생을 조종(사용)하기 위해 s1이라는 이름을 붙여라


        ss[0] = student;
        ss[1] = new Student("s1", 90, 90, 90, "A");

        request.setAttribute("d", ss);


        ArrayList<Student> students = new ArrayList<>();
        students.add(student);
        students.add(ss[0]);
        students.add(ss[1]);
        students.add(new Student("s2", 60, 70, 65, "B"));

        request.setAttribute("students", students);

    }
}
