<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Your Shopping Cart</title>
    <link href="${pageContext.request.contextPath}/css/customerCart.css" rel="stylesheet" type="text/css">
</head>
<body>

<h2 style="text-align: center">${customerModel.name}'s Shopping Cart</h2>
<p style="text-align: center"><a  href="${pageContext.request.contextPath}/">Home</a></p>
<p style="text-align: right">You are logged in as: ${customerModel.name}</p>
<hr>

<c:if test="${not empty customerCartModel.cartItemModelSet}">
    <table border="1">
        <thead>
        <tr>
            <th>Item ID</th>
            <th>Inventory Name</th>
            <th>Quantity</th>
            <th>Unit Price</th>
            <th>Total Price</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cartItem" items="${customerCartModel.cartItemModelSet}">
            <tr>
                <td>${cartItem.itemId}</td>
                <td>${cartItem.inventoryModel.inventoryName}</td>
                <td>${cartItem.quantity}</td>
                <td>${cartItem.inventoryModel.price}</td>
                <td>${cartItem.quantity * cartItem.inventoryModel.price}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/customer/removeFromCart/${cartItem.itemId}/${customerCartModel.cartId}">Remove</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <h3 class="total">Total:
        <c:set var="totalPrice" value="0"/>
        <c:forEach var="item" items="${customerCartModel.cartItemModelSet}">
            <c:set var="totalPrice" value="${totalPrice + item.quantity * item.inventoryModel.price}"/>
        </c:forEach>
            ${totalPrice}
    </h3>
<br><br>
    <a href="${pageContext.request.contextPath}/customer/checkout" class="checkout-button">Proceed to Checkout</a>

</c:if>

<c:if test="${empty customerCartModel.cartItemModelSet}">
    <p>Your cart is empty.</p>
    <a  href="${pageContext.request.contextPath}/customer/dashboard" class="button">Continue Shopping</a>
</c:if>

<hr>
<a href="${pageContext.request.contextPath}/customer/dashboard"  class="button">Back to Dashboard</a>
<a href="${pageContext.request.contextPath}/user/logout" class="button">Logout</a>

</body>
</html>
