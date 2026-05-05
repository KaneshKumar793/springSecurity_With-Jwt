package com.kanesh.Spring_Sec_Demo.controller;

import com.kanesh.Spring_Sec_Demo.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentContoller {

//    REST APIs using stateless authentication like JWT do not require CSRF protection,
//    but session-based authentication does because cookies are automatically sent by the browser.

    List<Student> students = new ArrayList<>(List.of(
            new Student(1, "kanesh" , "java"),
            new Student(2, "Rohit" , "devops")
    ));


    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return ( CsrfToken)  request.getAttribute("_csrf");
    }




    @GetMapping("students")
    public List<Student> getStudents(){
        return students;
    }
    @PostMapping("student")
    public void aadStudent(@RequestBody Student student){
      students.add(student);
    }
}
