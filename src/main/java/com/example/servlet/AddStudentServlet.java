package com.example.servlet;

import com.example.service.StudentService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {

    private final StudentService service = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/add-student.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String nom     = request.getParameter("nom");
        String prenom  = request.getParameter("prenom");
        String email   = request.getParameter("email");
        String ageStr  = request.getParameter("age");
        String niveau  = request.getParameter("niveau");
        String filiere = request.getParameter("filiere");

        try {
            int age = Integer.parseInt(ageStr.trim());
            service.addStudent(nom, prenom, email, age, niveau, filiere);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "L'age doit être un nombre entier.");
            request.getRequestDispatcher("/views/add-student.jsp").forward(request, response);
            return;
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/views/add-student.jsp").forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }
}