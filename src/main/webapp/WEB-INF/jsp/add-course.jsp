<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Course</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="topbar">
        <a class="brand" href="${pageContext.request.contextPath}/">Student Course Management</a>
        <div class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/students/add">Add Student</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/list">View Records</a>
        </div>
    </div>

    <div class="form-card">
        <h1 class="page-title">Add New Course</h1>
        <p class="section-subtitle">Enter the course details and optionally connect students with it.</p>

        <form:form method="post" action="${pageContext.request.contextPath}/courses/save" modelAttribute="courseForm">
            <form:errors path="*" cssClass="alert error-alert" element="div"/>

            <div class="form-grid">
                <div class="form-group">
                    <label class="form-label" for="title">Course Title</label>
                    <form:input path="title" id="title" cssClass="form-control" placeholder="Enter course title"/>
                    <form:errors path="title" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="courseCode">Course Code</label>
                    <form:input path="courseCode" id="courseCode" cssClass="form-control" placeholder="Example: CSE-101"/>
                    <form:errors path="courseCode" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="credits">Credits</label>
                    <form:input path="credits" id="credits" type="number" cssClass="form-control" placeholder="Enter credits"/>
                    <form:errors path="credits" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label class="form-label" for="instructorName">Instructor Name</label>
                    <form:input path="instructorName" id="instructorName" cssClass="form-control" placeholder="Enter instructor name"/>
                    <form:errors path="instructorName" cssClass="field-error"/>
                </div>
            </div>

            <div class="form-group">
                <label class="form-label">Assign Students</label>
                <p class="helper-text">This is optional. You can choose multiple students.</p>

                <c:choose>
                    <c:when test="${not empty students}">
                        <div class="checkbox-grid">
                            <c:forEach var="student" items="${students}">
                                <label class="checkbox-card">
                                    <form:checkbox path="studentIds" value="${student.id}"/>
                                    <span>
                                        <strong><c:out value="${student.fullName}"/></strong>
                                        <small><c:out value="${student.department}"/> | <c:out value="${student.email}"/></small>
                                    </span>
                                </label>
                            </c:forEach>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-note">No students are available right now. Please add a student first if needed.</div>
                    </c:otherwise>
                </c:choose>
            </div>

            <div class="button-row" style="margin-top: 22px;">
                <button type="submit" class="button-primary">Save Course</button>
                <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Back to List</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
