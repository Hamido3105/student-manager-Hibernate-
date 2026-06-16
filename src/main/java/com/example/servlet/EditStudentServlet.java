package com.example.servlet;

import com.example.model.Student;
import com.example.service.StudentService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/edit-student")
public class EditStudentServlet extends HttpServlet {

    private final StudentService service = new StudentService();

    // GET : afficher le formulaire pré-rempli
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/students");
            return;
        }

        Student student = service.getStudentById(Integer.parseInt(idParam));
        if (student == null) {
            response.sendRedirect(request.getContextPath() + "/students");
            return;
        }

        request.setAttribute("student", student);
        request.getRequestDispatcher("/views/edit-student.jsp")
               .forward(request, response);
    }

    // POST : traiter la modification
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String idParam = request.getParameter("id");
        String nom     = request.getParameter("nom");
        String prenom  = request.getParameter("prenom");
        String email   = request.getParameter("email");
        String ageStr  = request.getParameter("age");
        String niveau  = request.getParameter("niveau");
        String filiere = request.getParameter("filiere");

        try {
            int id  = Integer.parseInt(idParam);
            int age = Integer.parseInt(ageStr.trim());
            service.updateStudent(id, nom, prenom, email, age, niveau, filiere);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "L'age doit être un nombre entier.");
            request.getRequestDispatcher("/views/edit-student.jsp").forward(request, response);
            return;
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/views/edit-student.jsp").forward(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }
}