<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>User Registration</title>
    <link href="${pageContext.request.contextPath}/css/register.css" rel="stylesheet" type="text/css">
</head>
<body>
<h1 style="text-align: center">User Registration Form</h1>
<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>

<hr>

<form action="${pageContext.request.contextPath}/user/registerUser" method="post">
    <div style="text-align: center">
        <div>
                <label for="name"> User Name: </label>
                <input name="name" type="text" placeholder="Full Name " id="name" required/>
            </div>
            <br>
            <div>
                <label for="email"> User Email: </label>
                <input name="email" type="email" placeholder="Email" id="email" required>
            </div>
            <br>
            <div>
                <label for="mobile"> User Mobile: </label>
                <input name="mobile" type="text" placeholder="Mobile No" id="mobile" required/>
            </div>
            <br>
            <div>
                <label for="userName"> Username: </label>
                <input name="userName" type="text" placeholder="Username" id="userName" required/>
            </div>
            <br>
            <div>
                <label for="password"> Password: </label>
                <input name="password" type="password" placeholder="Password" id="password" required/>
            </div>
            <br>
            <div>
                <label for="role">Select Role: </label>
                <select name="selectedRole" id="role" required>
                    <option value="">--Select Role--</option>
                    <option value="ADMIN">ADMIN</option>
                    <option value="CUSTOMER">CUSTOMER</option>
                    <option value="VENDOR">VENDOR</option>
                </select>
            </div>
            <br>
            <div>
                <input type="submit" name="submit" value="Register"/>
            </div>
        </div>

    <c:if test="${not empty success}">
        <p style="text-align: center;color: green">${success}</p>
    </c:if>

    <c:if test="${not empty error}">
        <h3><p style="text-align: center;color: darkred">${error}</p></h3>
    </c:if>

    <br>
    <p style="text-align: center; color: #007BFF">Already a User?</p>
    <a style="text-align: center; color: #007BFF" href="${pageContext.request.contextPath}/user/login">Login here</a>
</form>

</body>
</html>
