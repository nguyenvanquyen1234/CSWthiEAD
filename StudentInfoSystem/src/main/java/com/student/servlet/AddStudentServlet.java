package com.student.servlet;

import com.student.dao.StudentDAO;
import com.student.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    
    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set character encoding
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        // Get parameters from form
        String studentId = request.getParameter("studentId");
        String studentName = request.getParameter("studentName");
        String subjectName = request.getParameter("subjectName");
        String creditStr = request.getParameter("credit");
        
        // Validate input
        if (studentId == null || studentId.trim().isEmpty() ||
            studentName == null || studentName.trim().isEmpty() ||
            subjectName == null || subjectName.trim().isEmpty() ||
            creditStr == null || creditStr.trim().isEmpty()) {
            
            request.setAttribute("message", "All fields are required!");
            request.setAttribute("messageType", "error");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        
        try {
            int credit = Integer.parseInt(creditStr);
            
            // Create new student
            Student student = new Student(studentId, studentName, subjectName, credit);
            
            // Add student to database
            if (studentDAO.addStudent(student)) {
                request.setAttribute("message", "Student added successfully!");
                request.setAttribute("messageType", "success");
            } else {
                request.setAttribute("message", "Student ID already exists!");
                request.setAttribute("messageType", "error");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Invalid credit value!");
            request.setAttribute("messageType", "error");
        }
        
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
