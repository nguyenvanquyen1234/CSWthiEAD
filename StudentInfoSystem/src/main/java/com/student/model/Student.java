package com.student.model;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String studentId;
    private String studentName;
    private String subjectName;
    private Double score1;
    private Double score2;
    private int credit;
    private String grade;
    
    // Constructors
    public Student() {
    }
    
    public Student(String studentId, String studentName, String subjectName, int credit) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.subjectName = subjectName;
        this.credit = credit;
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
    
    public Double getScore1() {
        return score1;
    }
    
    public void setScore1(Double score1) {
        this.score1 = score1;
    }
    
    public Double getScore2() {
        return score2;
    }
    
    public void setScore2(Double score2) {
        this.score2 = score2;
    }
    
    public int getCredit() {
        return credit;
    }
    
    public void setCredit(int credit) {
        this.credit = credit;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    // Calculate grade based on formula: Grade = 0.3 × score1 + 0.7 × score2
    public void calculateGrade() {
        if (score1 != null && score2 != null) {
            double finalScore = 0.3 * score1 + 0.7 * score2;
            if (finalScore >= 8.0 && finalScore <= 10.0) {
                this.grade = "A";
            } else if (finalScore >= 6.5) {
                this.grade = "B";
            } else if (finalScore >= 5.0) {
                this.grade = "C";
            } else if (finalScore >= 4.0) {
                this.grade = "D";
            } else {
                this.grade = "F";
            }
        }
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", subjectName='" + subjectName + '\'' +
                ", score1=" + score1 +
                ", score2=" + score2 +
                ", credit=" + credit +
                ", grade='" + grade + '\'' +
                '}';
    }
}
