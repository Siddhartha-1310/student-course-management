<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="page-shell">
    <div class="topbar">
        <a class="brand" href="${pageContext.request.contextPath}/">Student Course Management</a>
        <div class="nav-links">
            <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
            <a class="nav-link" href="${pageContext.request.contextPath}/list">View Records</a>
        </div>
    </div>

    <div class="error-card">
        <h1>${errorTitle}</h1>
        <div class="alert error-alert">${errorMessage}</div>
        <p class="muted-text">Request Path: ${path}</p>

        <div class="button-row" style="margin-top: 18px;">
            <a class="button-link primary" href="${pageContext.request.contextPath}/">Back to Home</a>
            <a class="button-link secondary" href="${pageContext.request.contextPath}/list">Go to List</a>
        </div>
    </div>
</div>
</body>
</html>
