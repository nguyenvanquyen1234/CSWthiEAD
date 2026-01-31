# Student Information System

## Mô tả
Hệ thống quản lý thông tin sinh viên được xây dựng bằng Java EE (Servlet, JSP) theo yêu cầu đề thi Enterprise Application Development in Java EE.

## Tính năng
✅ **Add Student**: Thêm sinh viên mới với thông tin: Student ID, Student Name, Subject Name, Credit
✅ **Add Score**: Nhập điểm cho sinh viên (Score 1, Score 2) và tự động tính Grade
✅ **View Students**: Hiển thị danh sách tất cả sinh viên
✅ **Grade Calculation**: Tự động tính Grade theo công thức: Grade = 0.3 × Score1 + 0.7 × Score2

## Công thức tính Grade
- **Grade = 0.3 × Score1 + 0.7 × Score2**
- Score từ 8.0 đến 10: Grade A
- Score từ 6.5 đến 7.9: Grade B
- Score từ 5.0 đến 6.4: Grade C
- Score từ 4.0 đến 4.9: Grade D
- Score dưới 4.0: Grade F

## Cấu trúc project
```
StudentInfoSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/student/
│       │       ├── model/
│       │       │   └── Student.java
│       │       ├── dao/
│       │       │   └── StudentDAO.java
│       │       └── servlet/
│       │           ├── AddStudentServlet.java
│       │           ├── AddScoreServlet.java
│       │           └── ViewStudentServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── css/
│           │   └── style.css
│           ├── js/
│           │   └── script.js
│           ├── index.jsp
│           └── error.jsp
└── pom.xml
```

## Yêu cầu hệ thống
- JDK 8 trở lên
- Apache Tomcat 9.x hoặc 10.x
- Maven 3.6 trở lên (optional, để build project)

## Cách cài đặt và chạy

### Cách 1: Sử dụng Eclipse/IntelliJ IDEA
1. Import project vào IDE
2. Cấu hình Tomcat server
3. Deploy và chạy project
4. Truy cập: http://localhost:8080/StudentInfoSystem/

### Cách 2: Sử dụng Maven và Tomcat
1. Build project với Maven:
```bash
cd StudentInfoSystem
mvn clean package
```

2. Copy file WAR vào Tomcat:
```bash
cp target/StudentInfoSystem.war $TOMCAT_HOME/webapps/
```

3. Khởi động Tomcat:
```bash
$TOMCAT_HOME/bin/startup.sh  # Linux/Mac
$TOMCAT_HOME/bin/startup.bat # Windows
```

4. Truy cập: http://localhost:8080/StudentInfoSystem/

### Cách 3: Chạy trực tiếp với Maven Tomcat Plugin
1. Thêm plugin vào pom.xml (đã có sẵn)
2. Chạy lệnh:
```bash
mvn tomcat7:run
```

3. Truy cập: http://localhost:8080/StudentInfoSystem/

## Hướng dẫn sử dụng

### 1. Thêm sinh viên
- Click tab "Add Student"
- Nhập Student ID, Student Name, Subject Name, Credit
- Click "Add Student"

### 2. Nhập điểm
- Click tab "Add Score"
- Chọn Student ID từ dropdown
- Nhập Score 1 và Score 2
- Click "Add Score"
- Hệ thống tự động tính Grade

### 3. Xem danh sách
- Click tab "View Students"
- Xem toàn bộ danh sách sinh viên với điểm và grade

## Công nghệ sử dụng
- **Backend**: Java EE (Servlet 4.0, JSP 2.3)
- **Frontend**: HTML, CSS, JavaScript
- **Server**: Apache Tomcat
- **Build Tool**: Maven

## Tác giả
Hanoi University of Science and Technology
Enterprise Application Development in Java EE - SET01
