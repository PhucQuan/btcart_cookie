<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Checkout</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style/main.css" type="text/css"/>
    <style>
        /* CSS riêng cho trang checkout để căn chỉnh tổng tiền */
        .total-row td {
            border-top: 2px solid black;
            font-weight: bold;
            font-size: 1.2em;
            background-color: #f9f9f9;
        }
        .thanks-msg {
            color: green;
            font-weight: bold;
            margin-bottom: 1em;
        }
    </style>
</head>
<body>

    <h1>Invoice</h1>

    <p>Please review your order:</p>

    <table>
        <tr>
            <th>Quantity</th>
            <th>Description</th>
            <th>Price</th>
            <th>Amount</th>
        </tr>

        <%-- Vòng lặp hiển thị sản phẩm (Chỉ xem, không sửa) --%>
        <c:forEach var="item" items="${cart.items}">
            <tr>
                <td style="text-align: center;">${item.quantity}</td>
                <td>${item.product.description}</td>
                <td>${item.product.priceCurrencyFormat}</td>
                <td>${item.totalCurrencyFormat}</td>
            </tr>
        </c:forEach>

        <%-- Dòng Tổng cộng (Grand Total) --%>
        <tr class="total-row">
            <td colspan="3" style="text-align: right;">Total Invoice:</td>
            <td style="text-align: right;">${cart.invoiceAmountCurrencyFormat}</td>
        </tr>
    </table>

    <br>
    
    <p>To process this order, click the "Process Payment" button.</p>

    <form action="index.jsp" method="get" style="display: inline;">
        <input type="submit" value="Continue Shopping">
    </form>

    <form action="cart" method="post" style="display: inline;">
        <input type="hidden" name="action" value="process">
        <input type="submit" value="Process Payment">
    </form>

</body>
</html>