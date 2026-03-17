<%--
  Created by IntelliJ IDEA.
  User: narenpratap
  Date: 9/22/24
  Time: 5:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java"  %>
<html>
<head>
    <title>Vendor Dashboard</title>

    <link href="${pageContext.request.contextPath}/css/customerDashboard.css" rel="stylesheet" type="text/css">
</head>
<body>
<h1>Vendor Dashboard</h1>
<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>
<p style="text-align: right">You are logged in as: ${vendor.name}</p>
<hr>

<a href="${pageContext.request.contextPath}/vendor/addInventoryPage">Add Inventory Manually</a>

<br>
<br>

<a href="${pageContext.request.contextPath}/vendor/uploadExcelPage">Upload Excel to add inventory</a>

<br>
<br>

<a href="${pageContext.request.contextPath}/vendor/viewInventory" >View Inventory</a>

<br>
<br>
<a href="${pageContext.request.contextPath}/user/logout">Logout</a>





</body>
</html>
