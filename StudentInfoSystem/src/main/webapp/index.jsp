<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.student.model.Student" %>
<%@ page import="com.student.dao.StudentDAO" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Information System</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🎓 Student Information System</h1>
            <p>Hanoi University of Science and Technology - Enterprise Application Development in Java EE</p>
        </div>

        <!-- Message Display -->
        <% 
            String message = (String) request.getAttribute("message");
            String messageType = (String) request.getAttribute("messageType");
            if (message != null && messageType != null) {
        %>
            <div class="message <%= messageType %>">
                <%= message %>
            </div>
        <% } %>

        <!-- Tabs -->
        <div class="tabs">
            <button class="tab-button active" onclick="switchTab('student')">
                👤 Add Student
            </button>
            <button class="tab-button" onclick="switchTab('score')">
                📝 Add Score
            </button>
            <button class="tab-button" onclick="switchTab('view')">
                📊 View Students
            </button>
        </div>

        <!-- Tab Add Student -->
        <div id="student-tab" class="tab-content active">
            <h2>Add New Student</h2>
            <form action="addStudent" method="post">
                <div class="form-row">
                    <div class="form-group">
                        <label for="studentId">Student ID</label>
                        <input type="text" id="studentId" name="studentId" required 
                               placeholder="Enter student ID (e.g., 20071A1)">
                    </div>
                    <div class="form-group">
                        <label for="studentName">Student Name</label>
                        <input type="text" id="studentName" name="studentName" required 
                               placeholder="Enter student name">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="subjectName">Subject Name</label>
                        <input type="text" id="subjectName" name="subjectName" required 
                               placeholder="Enter subject name (e.g., JAVA)">
                    </div>
                    <div class="form-group">
                        <label for="credit">Credit</label>
                        <input type="number" id="credit" name="credit" required 
                               placeholder="Enter credit (e.g., 3)" min="1" max="10">
                    </div>
                </div>
                <button type="submit" class="btn">➕ Add Student</button>
            </form>
        </div>

        <!-- Tab Add Score -->
        <div id="score-tab" class="tab-content">
            <h2>Add Score for Student</h2>
            <form action="addScore" method="post">
                <div class="form-row">
                    <div class="form-group">
                        <label for="scoreStudentId">Student ID</label>
                        <select id="scoreStudentId" name="studentId" required>
                            <option value="">-- Select Student --</option>
                            <% 
                                StudentDAO dao = new StudentDAO();
                                List<Student> studentList = dao.getAllStudents();
                                for (Student s : studentList) {
                            %>
                                <option value="<%= s.getStudentId() %>">
                                    <%= s.getStudentId() %> - <%= s.getStudentName() %>
                                </option>
                            <% } %>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Subject</label>
                        <input type="text" id="displaySubject" readonly 
                               placeholder="Subject will be displayed here">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="score1">Score 1</label>
                        <input type="number" id="score1" name="score1" required 
                               placeholder="Enter score 1" min="0" max="10" step="0.1">
                    </div>
                    <div class="form-group">
                        <label for="score2">Score 2</label>
                        <input type="number" id="score2" name="score2" required 
                               placeholder="Enter score 2" min="0" max="10" step="0.1">
                    </div>
                </div>
                <button type="submit" class="btn btn-secondary">📝 Add Score</button>
            </form>

            <div class="grade-info">
                <h3>Grade Conversion Table</h3>
                <table class="grade-table">
                    <tr>
                        <td><strong>Score:</strong></td>
                        <td>8.0 to 10</td>
                        <td><strong>Grade:</strong> A</td>
                    </tr>
                    <tr>
                        <td></td>
                        <td colspan="2"><em>Formula: Grade = 0.3 × Score1 + 0.7 × Score2</em></td>
                    </tr>
                </table>
            </div>
        </div>

        <!-- Tab View Students -->
        <div id="view-tab" class="tab-content">
            <h2>Student Information List</h2>
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Student Id</th>
                        <th>Student Name</th>
                        <th>Subject Name</th>
                        <th>Score 1</th>
                        <th>Score 2</th>
                        <th>Credit</th>
                        <th>Grade</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        List<Student> students = dao.getAllStudents();
                        if (students.isEmpty()) {
                    %>
                        <tr>
                            <td colspan="8" style="text-align: center; color: #999;">
                                No students added yet
                            </td>
                        </tr>
                    <% 
                        } else {
                            int index = 1;
                            for (Student student : students) {
                    %>
                        <tr>
                            <td><%= index++ %></td>
                            <td><%= student.getStudentId() %></td>
                            <td><%= student.getStudentName() %></td>
                            <td><%= student.getSubjectName() %></td>
                            <td><%= student.getScore1() != null ? String.format("%.1f", student.getScore1()) : "-" %></td>
                            <td><%= student.getScore2() != null ? String.format("%.1f", student.getScore2()) : "-" %></td>
                            <td><%= student.getCredit() %></td>
                            <td><%= student.getGrade() != null ? student.getGrade() : "-" %></td>
                        </tr>
                    <% 
                            }
                        }
                    %>
                </tbody>
            </table>
        </div>
    </div>

    <script src="js/script.js"></script>
</body>
</html>
