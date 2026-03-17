<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: narenpratap
  Date: 9/23/24
  Time: 1:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>All Users List:</title>
  <link href="${pageContext.request.contextPath}/css/viewAllUsers.css" rel="stylesheet" type="text/css">
</head>
<body>
<h1 style="text-align: center">Users List</h1>
<p style="text-align: center"><a  href="${pageContext.request.contextPath}/">Home</a></p>
<hr>

<table>
  <thead>
  <tr>
    <th>User Id</th>
    <th>Name</th>
    <th>Email</th>
    <th>Mobile</th>
    <th>Username</th>
<%--    <th>Password</th>--%>
    <th>Roles | Action</th>
    <th>Add Role</th>
<%--    <th>Delete User</th>--%>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="user" items="${userModels}">
    <tr>
      <td>${user.userId}</td>
      <td>${user.name}</td>
      <td>${user.email}</td>
      <td>${user.mobile}</td>
      <td>${user.userName}</td>
<%--      <td>${user.password}</td>--%>
      <td>
        <c:forEach var="role" items="${user.roleSet}">
          ${role.roleName} |
          <a href="${pageContext.request.contextPath}/admin/deleteRole/${user.userId}/${role.roleId}">Delete</a>
          <br>
        </c:forEach>
      </td>
      <td>
        <form action="${pageContext.request.contextPath}/admin/addRole/${user.userId}" method="post" >
          <label for="role">Select Role</label>
          <select name="role" id="role">
            <option disabled selected>--Select Role--</option>
            <option value="ADMIN">ADMIN</option>
            <option value="CUSTOMER">CUSTOMER</option>
            <option value="VENDOR">VENDOR</option>
          </select>
          <input type="submit" value="Add">
        </form>
      </td>

    </tr>
  </c:forEach>
  </tbody>
</table>
<br>
<br>
<c:if test="${not empty success}">
  <p style="text-align: center;color: green">${success}</p>
</c:if>

<c:if test="${not empty error}">
  <h3><p style="text-align: center;color: darkred">${error}</p></h3>
</c:if>

<!-- Back button to Admin Dashboard -->
<a href="${pageContext.request.contextPath}/admin/dashboard" class="button">Back to Admin Dashboard</a>


</body>


</html>
