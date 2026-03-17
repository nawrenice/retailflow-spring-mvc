<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Inventory List</title>
  <link href="${pageContext.request.contextPath}/css/viewAllInventory.css" rel="stylesheet" type="text/css">
</head>
<body>

<h1 style="text-align: center">Inventory List</h1>

<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>

<hr>


<table>
  <thead>
  <tr>
    <th>Category</th>
    <th>Inventory Name</th>
    <th>Quantity</th>
    <th>Price</th>
    <th>Description</th>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="category" items="${categoryModelList}">
    <c:forEach var="inventory" items="${category.inventoryList}">
      <tr>
        <td>${category.categoryName}</td>
        <td>${inventory.inventoryName}</td>
        <td>${inventory.quantity}</td>
        <td>${inventory.price}</td>
        <td>${inventory.description}</td>
      </tr>
    </c:forEach>
  </c:forEach>
  </tbody>
</table>
<br>
<br>
<c:choose>
  <c:when test="${userRole == 'VENDOR'}">
    <!-- Back button to Vendor Dashboard -->
    <a href="${pageContext.request.contextPath}/vendor/dashboard" class="back-button">Back to Vendor Dashboard</a>
  </c:when>

  <c:when test="${userRole == 'ADMIN'}">
    <!-- Back button to Admin Dashboard -->
    <a href="${pageContext.request.contextPath}/admin/dashboard" class="back-button">Back to Admin Dashboard</a>

  </c:when>
</c:choose>




<%--<!-- Back button to Vendor Dashboard -->--%>
<%--  <a href="${pageContext.request.contextPath}/vendor/dashboard" class="back-button">Back to Vendor Dashboard</a>--%>


<!-- Export to Excel Button -->
<a href="${pageContext.request.contextPath}/vendor/exportToExcel" class="export-button">Export to Excel</a>



</body>
</html>
