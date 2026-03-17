<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: narenpratap
  Date: 9/27/24
  Time: 12:24 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>upload Excel</title>
  <link href="${pageContext.request.contextPath}/css/uploadExcel.css" rel="stylesheet" type="text/css">

</head>
<body>

<h1>Upload Excel File</h1>
<hr>



<form action="${pageContext.request.contextPath}/vendor/uploadExcel" method="post" enctype="multipart/form-data">
  <label for="file">Choose Excel File:</label>
  <input type="file" id="file" name="file" accept=".xls, .xlsx" required>
  <br><br>
  <button type="submit">Upload</button>
</form>

<a href="${pageContext.request.contextPath}/vendor/dashboard" class="back-button">Back to Dashboard</a>

<br>
<br>


<c:if test="${not empty error}">
  <div style="color: red;">${error}</div>
</c:if>
<c:if test="${not empty message}">
  <div style="color: green;">${message}</div>
</c:if>
</body>
</html>
