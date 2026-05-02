<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student and Course List</title>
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
        </div>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert success-alert">${successMessage}</div>
    </c:if>

    <div class="table-card">
        <div class="section-header">
            <div>
                <h2>Students List</h2>
                <p class="section-subtitle">All students with their current course enrollments.</p>
            </div>
            <a class="button-link secondary" href="${pageContext.request.contextPath}/students/add">Add Another Student</a>
        </div>

        <div class="table-wrap">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Age</th>
                    <th>Department</th>
                    <th>Enrolled Courses</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty students}">
                        <c:forEach var="student" items="${students}">
                            <tr>
                                <td>${student.id}</td>
                                <td><c:out value="${student.fullName}"/></td>
                                <td><c:out value="${student.email}"/></td>
                                <td>${student.age}</td>
                                <td><c:out value="${student.department}"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty student.courses}">
                                            <div class="tag-list">
                                                <c:forEach var="course" items="${student.courses}">
                                                    <span class="tag"><c:out value="${course.title}"/></span>
                                                </c:forEach>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="muted-text">No course selected</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a class="button-link secondary" href="${pageContext.request.contextPath}/students/edit/${student.id}">Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="7">No students found.</td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <div class="table-card">
        <div class="section-header">
            <div>
                <h2>Courses List</h2>
                <p class="section-subtitle">All courses with the students connected to each course.</p>
            </div>
            <a class="button-link secondary" href="${pageContext.request.contextPath}/courses/add">Add Another Course</a>
        </div>

        <div class="table-wrap">
            <table class="data-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Code</th>
                    <th>Credits</th>
                    <th>Instructor</th>
                    <th>Students</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${not empty courses}">
                        <c:forEach var="course" items="${courses}">
                            <tr>
                                <td>${course.id}</td>
                                <td><c:out value="${course.title}"/></td>
                                <td><c:out value="${course.courseCode}"/></td>
                                <td>${course.credits}</td>
                                <td><c:out value="${course.instructorName}"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty course.students}">
                                            <div class="tag-list">
                                                <c:forEach var="student" items="${course.students}">
                                                    <span class="tag"><c:out value="${student.fullName}"/></span>
                                                </c:forEach>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="muted-text">No students assigned</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a class="button-link secondary" href="${pageContext.request.contextPath}/courses/edit/${course.id}">Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="7">No courses found.</td>
                        </tr>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <div class="content-card">
        <h2>INNER JOIN Query Output</h2>
        <p class="section-subtitle">
            This section uses the custom repository method with JPQL INNER JOIN to fetch only students who are enrolled in at least one course.
        </p>

        <c:choose>
            <c:when test="${not empty joinedStudents}">
                <div class="join-grid">
                    <c:forEach var="student" items="${joinedStudents}">
                        <div class="join-card">
                            <h3><c:out value="${student.fullName}"/></h3>
                            <p class="muted-text"><c:out value="${student.email}"/></p>
                            <ul>
                                <c:forEach var="course" items="${student.courses}">
                                    <li><c:out value="${course.title}"/> (<c:out value="${course.courseCode}"/>)</li>
                                </c:forEach>
                            </ul>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="empty-note">No enrolled students found from the INNER JOIN query.</div>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
