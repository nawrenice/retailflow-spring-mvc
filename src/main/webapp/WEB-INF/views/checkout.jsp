<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: narenpratap
  Date: 9/29/24
  Time: 9:40 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Checkout</title>

    <link href="${pageContext.request.contextPath}/css/checkout.css" rel="stylesheet" type="text/css">

        <script src="${pageContext.request.contextPath}/js/checkout.js"></script> <!-- Link to JavaScript -->
</head>
<body>
<h1>Customer Checkout</h1>

<p style="text-align: center"><a  href="${pageContext.request.contextPath}/">Home</a></p>
<p style="text-align: right">You are logged in as: ${customerModel.name}</p>
<hr>

<table>
    <thead>
    <tr>
        <th>Inventory Name</th>
        <th>Quantity</th>
        <th>Price</th>
        <th>Total</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="item" items="${customerCartModel.cartItemModelSet}">
        <tr >
            <td>${item.inventoryModel.inventoryName}</td>
            <td>${item.quantity}</td>
            <td>${item.inventoryModel.price}</td>
            <td>${item.quantity * item.inventoryModel.price}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<button onclick="showCheckoutPopup()">Checkout</button>
<hr>
<br>
<a href="${pageContext.request.contextPath}/customer/dashboard"  class="checkout-button">Back to Dashboard</a>
<a href="${pageContext.request.contextPath}/user/logout" class="checkout-button">Logout</a>

<div id="overlay" class="overlay" onclick="closePopup()"></div>

<div id="successPopup" class="success-popup">
    <h2>Checkout Successful</h2>
    <p>Thank you <p style="font-style: italic">${customerModel.name}</p> for shopping with us!</p>

    <p>Your order details:</p>
    <table>
        <thead>
        <tr>
            <th>Item Name</th>
            <th>Quantity</th>
            <th>Price</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${customerCartModel.cartItemModelSet}">
            <tr>
                <td>${item.inventoryModel.inventoryName}</td>
                <td>${item.quantity}</td>
                <td>${item.quantity * item.inventoryModel.price}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <button onclick="closePopup()">Close</button>
</div>

</body>
</html>
