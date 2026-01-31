package com.student.servlet;

import com.student.dao.StudentDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/addScore")
public class AddScoreServlet extends HttpServlet {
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
        String score1Str = request.getParameter("score1");
        String score2Str = request.getParameter("score2");
        
        // Validate input
        if (studentId == null || studentId.trim().isEmpty() ||
            score1Str == null || score1Str.trim().isEmpty() ||
            score2Str == null || score2Str.trim().isEmpty()) {
            
            request.setAttribute("message", "All fields are required!");
            request.setAttribute("messageType", "error");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }
        
        try {
            double score1 = Double.parseDouble(score1Str);
            double score2 = Double.parseDouble(score2Str);
            
            // Validate score range
            if (score1 < 0 || score1 > 10 || score2 < 0 || score2 > 10) {
                request.setAttribute("message", "Scores must be between 0 and 10!");
                request.setAttribute("messageType", "error");
                request.getRequestDispatcher("index.jsp").forward(request, response);
                return;
            }
            
            // Update student scores
            if (studentDAO.updateScore(studentId, score1, score2)) {
                request.setAttribute("message", "Score added successfully!");
                request.setAttribute("messageType", "success");
            } else {
                request.setAttribute("message", "Student not found!");
                request.setAttribute("messageType", "error");
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("message", "Invalid score value!");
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
