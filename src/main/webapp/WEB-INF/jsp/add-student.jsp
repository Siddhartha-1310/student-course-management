<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Student</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="topbar">
        <a class="brand" href="${pageContext.request.contextPath}/">Student Course Management</a>
        <div class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/courses/add">Add Course</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/list">View Records</a>
        </div>
    </div>

    <div class="form-card">
        <h1 class="page-title">Add New Student</h1>
        <p class="section-subtitle">Fill the student details and choose the courses for enrollment.</p>

        <form:form method="post" action="${pageContext.request.contextPath}/students/save" modelAttribute="studentForm">
            <form:errors path="*" cssClass="alert error-alert" element="div"/>

            <div class="form-grid">
                <div class="form-group">
                    <label class="form-label" for="fullName">Full Name</label>
                    <form:input path="fullName" id="fullName" cssClass="form-control" placeholder="Enter student full name"/>
                    <form:errors path="fullName" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="email">Email</label>
                    <form:input path="email" id="email" cssClass="form-control" placeholder="Enter email address"/>
                    <form:errors path="email" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="age">Age</label>
                    <form:input path="age" id="age" type="number" cssClass="form-control" placeholder="Enter age"/>
                    <form:errors path="age" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="department">Department</label>
                    <form:input path="department" id="department" cssClass="form-control" placeholder="Enter department"/>
                    <form:errors path="department" cssClass="field-error"/>
                </div>
            </div>

            <div class="form-group">
                <label class="form-label">Enroll Courses</label>
                <p class="helper-text">This is optional. You can select multiple courses.</p>

                <c:choose>
                    <c:when test="${not empty courses}">
                        <div class="checkbox-grid">
                            <c:forEach var="course" items="${courses}">
                                <label class="checkbox-card">
                                    <form:checkbox path="courseIds" value="${course.id}"/>
                                    <span>
                                        <strong><c:out value="${course.title}"/></strong>
                                        <small><c:out value="${course.courseCode}"/> | <c:out value="${course.credits}"/> credits</small>
                                    </span>
                                </label>
                            </c:forEach>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-note">No courses are available right now. Please add a course first if needed.</div>
                    </c:otherwise>
                </c:choose>
            </div>

            <div class="button-row" style="margin-top: 22px;">
                <button type="submit" class="button-primary">Save Student</button>
                <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Back to List</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
