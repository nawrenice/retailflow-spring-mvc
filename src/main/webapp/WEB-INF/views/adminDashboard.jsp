<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: narenpratap
  Date: 9/22/24
  Time: 5:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Admin Dashboard</title>
    <link href="${pageContext.request.contextPath}/css/viewAllUsers.css" rel="stylesheet" type="text/css">

</head>
<body>
<h1>Admin Dashboard</h1>
<p style="text-align: center"><a  href="${pageContext.request.contextPath}/">Home</a></p>
<p style="text-align: right">You are logged in as: ${userModel.name}</p>

<hr>
<br>
<br>
<h3 style="text-align: center">******** Vendors List *********</h3>
<hr>
<table>
    <thead>
    <tr>
        <th>User </th>
        <th>Name </th>
        <th>Email </th>
        <th>Mobile </th>
        <th>Username </th>
<%--        <th>Password </th>--%>
        <th>Role</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="user" items="${vendors}">
<%--        <c:forEach var="role" items="${user.roleSet}">--%>
<%--            <c:if test="${role.roleName == 'VENDOR'}">--%>
                <tr>
                    <td>${user.userId}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.mobile}</td>
                    <td>${user.userName}</td>
<%--                    <td>${user.password}</td>--%>
                    <td>
                        <c:forEach var="role" items="${user.roleSet}">
                            <c:if test = "${role.roleName == 'VENDOR'}">
                                ${role.roleName}
<%--                                <a href="${pageContext.request.contextPath}/admin/deleteRole/${user.userId}/${role.roleId}">Delete</a>--%>

                            </c:if>
                        </c:forEach>
                    </td>
                </tr>
<%--            </c:if>--%>

<%--        </c:forEach>--%>
    </c:forEach>
    </tbody>
</table>
<br>
<br>
<hr>

<br>
<br>
<h3 style="text-align: center">******** Customer List *********</h3>
<hr>
<table>
    <thead>
    <tr>
        <th>User </th>
        <th>Name </th>
        <th>Email </th>
        <th>Mobile </th>
        <th>Username </th>
        <%--        <th>Password </th>--%>
        <th>Role</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="user" items="${customers}">
<%--        <c:forEach var="role" items="${user.roleSet}">--%>
<%--            <c:if test="${role.roleName == 'CUSTOMER'}">--%>
                <tr>
                    <td>${user.userId}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.mobile}</td>
                    <td>${user.userName}</td>
                        <%--                    <td>${user.password}</td>--%>
                    <td>
                        <c:forEach var="role" items="${user.roleSet}">
                            <c:if test = "${role.roleName == 'CUSTOMER'}">
                                ${role.roleName}
                                <%--                                <a href="${pageContext.request.contextPath}/admin/deleteRole/${user.userId}/${role.roleId}">Delete</a>--%>

                            </c:if>
                        </c:forEach>
                    </td>
                </tr>
<%--            </c:if>--%>
<%--        </c:forEach>--%>
    </c:forEach>
    </tbody>
</table>

<br>
<br>

<hr>
<br>
<br>
<h3 style="text-align: center"><a href="${pageContext.request.contextPath}/admin/viewAllUsersPage">View All Users</a></h3>

<br>

<hr>

<br>
<h3 style="text-align: center"><a href="${pageContext.request.contextPath}/vendor/viewInventory">View All Inventory</a></h3>

<br>
<hr>
<p style="text-align: center">
<a href="${pageContext.request.contextPath}/user/logout" class="logout-button">Logout</a>
</p>
</body>
</html>
