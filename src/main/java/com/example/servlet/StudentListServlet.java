package com.example.servlet;

import com.example.service.StudentService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private final StudentService service = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("students", service.getAllStudents());
        request.setAttribute("totalStudents", service.countStudents());

        request.getRequestDispatcher("/views/students.jsp")
               .forward(request, response);
    }
}