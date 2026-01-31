package com.student.dao;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class StudentDAO {
    // Using thread-safe list for concurrent access
    private static List<Student> students = new CopyOnWriteArrayList<>();
    
    // Add a new student
    public boolean addStudent(Student student) {
        // Check if student ID already exists
        if (findStudentById(student.getStudentId()) != null) {
            return false;
        }
        return students.add(student);
    }
    
    // Find student by ID
    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                return student;
            }
        }
        return null;
    }
    
    // Update student scores
    public boolean updateScore(String studentId, double score1, double score2) {
        Student student = findStudentById(studentId);
        if (student != null) {
            student.setScore1(score1);
            student.setScore2(score2);
            student.calculateGrade();
            return true;
        }
        return false;
    }
    
    // Get all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    // Delete student by ID
    public boolean deleteStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student != null) {
            return students.remove(student);
        }
        return false;
    }
    
    // Get count of students
    public int getStudentCount() {
        return students.size();
    }
    
    // Clear all students (for testing purposes)
    public void clearAll() {
        students.clear();
    }
}
