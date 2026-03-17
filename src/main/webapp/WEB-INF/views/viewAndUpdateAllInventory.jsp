<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inventory List</title>
    <link href="${pageContext.request.contextPath}/css/viewAllInventory.css" rel="stylesheet" type="text/css">
<%--    <script src="${pageContext.request.contextPath}/js/viewAllInventory.js"></script>--%>
</head>
<body>

<h1>Inventory List</h1>
<hr>


<table>
    <thead>
    <tr>
        <th>Category</th>
        <th>Inventory Name</th>
        <th>Quantity</th>
        <th>Price</th>
        <th>Description</th>
<%--        <th>Actions</th>--%>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="category" items="${categoryModelList}">
        <c:forEach var="inventory" items="${category.inventoryList}">
            <tr>
                <td>${category.categoryName}</td>
                <td><input type="text" value="${inventory.inventoryName}" name="inventoryName-${inventory.inventoryId}" /></td>
                <td><input type="number" value="${inventory.quantity}" name="quantity-${inventory.inventoryId}" /></td>
                <td><input type="text" value="${inventory.price}" name="price-${inventory.inventoryId}" /></td>
                <td><input type="text" value="${inventory.description}" name="description-${inventory.inventoryId}" /></td>
<%--                <td>--%>
<%--                    <button type="button" onclick="updateInventory(${inventory.inventoryId})">Update</button>--%>
<%--                    <button type="button" onclick="deleteInventory(${inventory.inventoryId})">Delete</button>--%>
<%--                </td>--%>
            </tr>
        </c:forEach>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
