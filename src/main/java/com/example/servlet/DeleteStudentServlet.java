package com.example.servlet;

import com.example.service.StudentService;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet {

    private final StudentService service = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                service.deleteStudent(Integer.parseInt(idParam));
            } catch (NumberFormatException ignored) {}
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }
}