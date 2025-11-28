<%-- File: src/main/webapp/GDThongKeNCC.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>Thống kê Nhà Cung Cấp theo Chi Phí Nhập Hàng</title>

    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <link rel="stylesheet" type="text/css" href="styles/GDThongKeNCC.css?v=1.0">
</head>
<body>
<nav class="navbar">
    <div class="user-info">
        Xin chào <strong>${sessionScope.auth.userName}</strong><br>
        <span class="role">Chức vụ: Nhân viên</span>
    </div>
    <div class="header">
        <h2>Báo cáo Thống kê Nhà Cung Cấp</h2>
    </div>
    <div class="logout">
        <form action="${pageContext.request.contextPath}/GDChinh.jsp" method="get" style="display: inline;">
            <button type="submit">Back</button>
        </form>
    </div>
</nav>
<div class="container">

    <div class="chart-container">
        <h3>Biểu đồ Tổng Chi Phí Nhập Hàng</h3>
        <canvas id="nhaCungCapChart"></canvas>
    </div>

    <p>Tổng chi phí nhập hàng được chi trả cho mỗi nhà cung cấp:</p>

    <table class="data-table">
        <thead>
        <tr>
            <th style="width: 10%;">STT</th>
            <th style="width: 20%;">Mã NCC</th>
            <th style="width: 40%;">Tên Nhà Cung Cấp</th>
            <th style="width: 30%;">Tổng Chi Phí Nhập Hàng</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${not empty requestScope.listThongKe}">
                <c:forEach var="ncc" items="${listThongKe}" varStatus="status">
                    <tr>
                        <td>${status.index + 1}</td>
                        <td>${ncc.maNCC}</td>
                        <td><a href="ncc-chitiet?id=${ncc.id}">${ncc.tenNCC}</a></td>
                        <td style="font-weight: bold;">
                            <fmt:formatNumber value="${ncc.tongChiPhi}" type="currency" currencyCode="VND" maxFractionDigits="0"/> VNĐ
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="4">Chưa có dữ liệu nhập hàng để thống kê.</td>
                </tr>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const listThongKe = [
            <c:forEach var="ncc" items="${listThongKe}" varStatus="status">
            {
                tenNCC: "${ncc.tenNCC}",
                tongChiPhi: ${ncc.tongChiPhi}
            }${!status.last ? "," : ""}
            </c:forEach>
        ];

        const labels = listThongKe.map(item => item.tenNCC);
        const dataValues = listThongKe.map(item => item.tongChiPhi);

        const ctx = document.getElementById('nhaCungCapChart').getContext('2d');
        new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Tổng Chi Phí Nhập Hàng (VNĐ)',
                    data: dataValues,
                    backgroundColor: 'rgba(54, 162, 235, 0.5)',
                    borderColor: 'rgba(54, 162, 235, 1)',
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                scales: {
                    y: {
                        beginAtZero: true,
                        title: {
                            display: true,
                            text: 'Chi Phí (VNĐ)'
                        }
                    }
                }
            }
        });
    });
</script>
</body>
</html>