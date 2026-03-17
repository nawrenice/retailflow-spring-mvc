<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>Customer Dashboard</title>
    <link href="${pageContext.request.contextPath}/css/customerDashboard.css" rel="stylesheet" type="text/css">
    <script src="${pageContext.request.contextPath}/js/customerDashboard.js"></script> <!-- Link to JavaScript -->
</head>
<body>
<h1>Customer Dashboard</h1>
<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>
<p style="text-align: right">You are logged in as: ${customer.name}</p>
<hr>


Select Category :
<form action="${pageContext.request.contextPath}/customer/getInventory" method="post">
    <select name="categoryId" onchange="this.form.submit()">
        <option value="" disabled selected>--Select Category--</option>
        <c:forEach var="category" items="${categoryModelList}">
            <option value="${category.categoryId}"
                    <c:if test="${categoryModel != null && categoryModel.categoryId == category.categoryId}">
                        selected
                    </c:if>
            >
                    ${category.categoryName}
            </option>
        </c:forEach>
    </select>
</form>

<c:choose>
    <c:when test="${not empty categoryModel}">
        <h3>Inventory for ${categoryModel.categoryName}:</h3>
        <table>
            <thead>
            <tr>
                <th>Inventory Name</th>
                <th>Quantity</th>
                <th>Price</th>
                <th>Description</th>
                <th>Add to Cart</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="inventory" items="${categoryModel.inventoryList}">
                <tr>
                    <td>${inventory.inventoryName}</td>
                    <td>${inventory.quantity}</td>
                    <td>${inventory.price}</td>
                    <td>${inventory.description}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/customer/addToCart/${inventory.inventoryId}"
                              method="post">
                            <input type="number" name="quantity" value="1" min="1" max="${inventory.quantity}"
                                   required/>
                            <button type="submit">Add to Cart</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:when>
    <c:otherwise>
        <h3>No inventory available for the selected category.</h3>
    </c:otherwise>
</c:choose>
<br>
<br>
<a href="${pageContext.request.contextPath}/customer/cart" class="button">Go to Cart</a>
<hr>

<a href="${pageContext.request.contextPath}/user/logout" class="button">Logout</a>
<hr>

<%--<c:if test="${not empty message}">--%>
<%--    <p style="color: green;">${message}</p>--%>
<%--</c:if>--%>

<%--<c:if test="${not empty message}">--%>
<%--    <h3><p style="text-align: center;color: green">${message}</p></h3>--%>
<%--</c:if>--%>

<!-- Message display area -->
<div id="message" style="display: none;">${message}</div> <!-- Store message for JS to read -->


</body>
</html>
