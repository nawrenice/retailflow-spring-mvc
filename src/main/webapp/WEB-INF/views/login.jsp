<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
  <title>User Login</title>
  <link href="${pageContext.request.contextPath}/css/login.css" rel="stylesheet" type="text/css">
</head>
<body>
<h1 style="text-align: center">User Login Form</h1>
<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>


<hr>

<form action="${pageContext.request.contextPath}/user/loginUser" method="post">
  <div style="text-align: center">
    <div>
      <label for="userName"> Username: </label>
      <input name="userName" placeholder="username" type="text" id="userName" required/>
    </div>
    <br>
    <div>
      <label for="password"> Password: </label>
      <input name="password" placeholder="password" type="password" id="password" required/>
    </div>
    <br>
    <div>
      <label for="role">Select Role: </label>
      <select name="selectedRole" id="role" required>
        <option disabled selected>--Select Role--</option>
        <option value="ADMIN">ADMIN</option>
        <option value="CUSTOMER">CUSTOMER</option>
        <option value="VENDOR">VENDOR</option>
      </select>
    </div>
    <br>
    <div>
      <input type="submit" name="submit" value="Login"/>
    </div>
  </div>

  <c:if test="${not empty error}">
    <h3><p style="text-align: center;color: darkred">${error}</p></h3>
  </c:if>


  <br>
  <p style="text-align: center; color: #007BFF">Not a User?</p>
  <p style="text-align: center; color: #007BFF" ><a href="${pageContext.request.contextPath}/user/register">Register Now</a>
  </p>
</form>

</body>
</html>
