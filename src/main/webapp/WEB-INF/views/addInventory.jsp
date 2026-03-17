<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java"  isELIgnored="false" %>
<html>
<head>
    <title>Add Inventory</title>
    <link href="${pageContext.request.contextPath}/css/addInventory.css" rel="stylesheet" type="text/css">

<%--    <script src="script.js"></script> <!-- Link to JavaScript -->--%>
</head>
<body>
<h1 style="text-align: center">Add Inventory</h1>
<p style="text-align: center"><a href="${pageContext.request.contextPath}/">Home</a></p>
<hr>

<form action="${pageContext.request.contextPath}/vendor/addInventory" method="post">
    <label for="inventoryName">Inventory Name:</label>
    <input type="text" id="inventoryName" name="inventoryName" required><br>

    <label for="quantity">Quantity:</label>
    <input type="number" id="quantity" name="quantity" required><br>

    <label for="price">Price:</label>
    <input type="number" step="0.01" id="price" name="price" required><br>

    <label for="description">Description:</label>
    <textarea id="description" name="description"></textarea><br>

    <label for="categoryName">Category:</label>
    <select id="categoryName" name="categoryName" required>
        <option value="">Select Category</option>
        <option value="Grocery">Grocery</option>
        <option value="Cosmetic">Cosmetic</option>
        <option value="Dairy">Dairy</option>
        <option value="new">Add New Category</option> <!-- Option to add a new category -->
    </select><br>

    <input type="text" id="newCategoryName" name="newCategoryName" placeholder="Enter new category name" style="display:none;"><br>

    <button type="submit">Add Inventory</button>

    <!-- Back button to Vendor Dashboard -->
    <a href="${pageContext.request.contextPath}/vendor/dashboard" class="back-button">Back to Dashboard</a>

</form>

<div>
    <c:if test="${not empty message}">
        <p style="color: green;">${message}</p>
    </c:if>
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>
</div>

<script>
    // JavaScript to handle showing/hiding the new category input
    document.getElementById('categoryName').addEventListener('change', function() {
        var newCategoryInput = document.getElementById('newCategoryName');
        if (this.value === 'new') {
            newCategoryInput.style.display = 'block';
        } else {
            newCategoryInput.style.display = 'none';
        }
    });
</script>

</body>
</html>
