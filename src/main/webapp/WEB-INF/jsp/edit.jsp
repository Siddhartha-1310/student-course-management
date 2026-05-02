<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Record</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="topbar">
        <a class="brand" href="${pageContext.request.contextPath}/">Student Course Management</a>
        <div class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/students/add">Add Student</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/courses/add">Add Course</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/list">View Records</a>
        </div>
    </div>

    <c:choose>
        <c:when test="${formType == 'student'}">
            <div class="form-card">
                <h1 class="page-title">Edit Student</h1>
                <p class="section-subtitle">Update student details and modify course enrollment.</p>

                <form:form method="post" action="${pageContext.request.contextPath}/students/update/${studentForm.id}" modelAttribute="studentForm">
                    <form:hidden path="id"/>
                    <form:errors path="*" cssClass="alert error-alert" element="div"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label class="form-label" for="fullName">Full Name</label>
                            <form:input path="fullName" id="fullName" cssClass="form-control"/>
                            <form:errors path="fullName" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="email">Email</label>
                            <form:input path="email" id="email" cssClass="form-control"/>
                            <form:errors path="email" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="age">Age</label>
                            <form:input path="age" id="age" type="number" cssClass="form-control"/>
                            <form:errors path="age" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="department">Department</label>
                            <form:input path="department" id="department" cssClass="form-control"/>
                            <form:errors path="department" cssClass="field-error"/>
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label">Update Courses</label>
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
                    </div>

                    <div class="button-row" style="margin-top: 22px;">
                        <button type="submit" class="button-primary">Update Student</button>
                        <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Back to List</a>
                    </div>
                </form:form>
            </div>
        </c:when>

        <c:otherwise>
            <div class="form-card">
                <h1 class="page-title">Edit Course</h1>
                <p class="section-subtitle">Update course details and change assigned students.</p>

                <form:form method="post" action="${pageContext.request.contextPath}/courses/update/${courseForm.id}" modelAttribute="courseForm">
                    <form:hidden path="id"/>
                    <form:errors path="*" cssClass="alert error-alert" element="div"/>

                    <div class="form-grid">
                        <div class="form-group">
                            <label class="form-label" for="title">Course Title</label>
                            <form:input path="title" id="title" cssClass="form-control"/>
                            <form:errors path="title" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="courseCode">Course Code</label>
                            <form:input path="courseCode" id="courseCode" cssClass="form-control"/>
                            <form:errors path="courseCode" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="credits">Credits</label>
                            <form:input path="credits" id="credits" type="number" cssClass="form-control"/>
                            <form:errors path="credits" cssClass="field-error"/>
                        </div>

                        <div class="form-group">
                            <label class="form-label" for="instructorName">Instructor Name</label>
                            <form:input path="instructorName" id="instructorName" cssClass="form-control"/>
                            <form:errors path="instructorName" cssClass="field-error"/>
                        </div>
                    </div>

                    <div class="form-group">
                        <label class="form-label">Update Students</label>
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
                    </div>

                    <div class="button-row" style="margin-top: 22px;">
                        <button type="submit" class="button-primary">Update Course</button>
                        <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Back to List</a>
                    </div>
                </form:form>
            </div>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
