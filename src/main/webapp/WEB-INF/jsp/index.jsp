<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Course Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="topbar">
        <a class="brand" href="${pageContext.request.contextPath}/">Student Course Management</a>
        <div class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/students/add">Add Student</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/courses/add">Add Course</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/list">View Records</a>
        </div>
    </div>

    <div class="hero-card">
        <div>
            <span class="badge">Spring Boot 4.0.6 + JSP + JPA</span>
            <h1>Manage students, courses, and enrollments from one simple dashboard.</h1>
            <p>
                This project uses Spring MVC, Spring Data JPA, JSP, JSTL, and H2 database.
                It supports create, read, and update operations for Student and Course entities.
            </p>
        </div>

        <c:if test="${not empty successMessage}">
            <div class="alert success-alert">${successMessage}</div>
        </c:if>

        <div class="button-row">
            <a class="button-link primary" href="${pageContext.request.contextPath}/students/add">Create Student</a>
            <a class="button-link secondary" href="${pageContext.request.contextPath}/courses/add">Create Course</a>
            <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Open List Page</a>
        </div>

        <div class="stats-grid">
            <div class="stat-card">
                <div class="stat-label">Total Students</div>
                <div class="stat-value">${studentCount}</div>
            </div>
            <div class="stat-card">
                <div class="stat-label">Total Courses</div>
                <div class="stat-value">${courseCount}</div>
            </div>
            <div class="stat-card">
                <div class="stat-label">Students With Enrollments</div>
                <div class="stat-value">${enrolledStudentCount}</div>
            </div>
        </div>
    </div>

    <div class="content-card">
        <h2>Quick Overview</h2>
        <p class="section-subtitle">
            The application starts with 10 students and 10 courses already inserted into the H2 database.
            You can add new data, edit old data, and view the many-to-many relationship on the list page.
        </p>

        <div class="feature-grid" style="margin-top: 20px;">
            <div class="mini-card">
                <h3>Student Form</h3>
                <p>Enter student details with validation and choose one or more courses during enrollment.</p>
            </div>
            <div class="mini-card">
                <h3>Course Form</h3>
                <p>Create courses with code, credits, instructor, and link them with selected students.</p>
            </div>
            <div class="mini-card">
                <h3>Read + Join Query</h3>
                <p>The list page shows students, courses, and an INNER JOIN result for enrolled students.</p>
            </div>
        </div>

        <div class="button-row" style="margin-top: 20px;">
            <a class="button-link secondary" href="${pageContext.request.contextPath}/h2-console" target="_blank">Open H2 Console</a>
        </div>
        <p class="footer-note">Use JDBC URL: <strong>jdbc:h2:mem:studentcoursedb</strong>, username <strong>sa</strong>, password blank.</p>
    </div>
</div>
</body>
</html>
