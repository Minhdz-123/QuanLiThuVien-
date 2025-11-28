<%-- Nguồn: src/main/webapp/GDChinh.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Giao diện Chính | Hệ thống Quản lí Cửa hàng Cho Thuê Truyện</title>
    <link rel="stylesheet" type="text/css" href="styles/GDChinh.css?v=3.0">
</head>
<body>

<c:if test="${empty sessionScope.auth}">
    <c:redirect url="login.jsp"/>
</c:if>

<nav class="navbar">
    <div class="user-info">
         Xin chào <strong>${sessionScope.auth.userName}</strong><br>
        <span class="role">Chức vụ: Nhân viên</span>
    </div>

    <div class="header">
        <h1>HỆ THỐNG QUẢN LÍ CỬA HÀNG CHO THUÊ TRUYỆN</h1>
        <h2>Mô đun 3: Quản lí Nhà Cung Cấp & Nhập Truyện</h2>
    </div>

    <div class="logout">
        <a href="${pageContext.request.contextPath}/logout">Đăng xuất</a>
    </div>
</nav>

<div class="nav-container">

    <div class="nav-item">
        <h2>Quản lí Nhà Cung Cấp</h2>
        <p>Thêm, sửa, xóa thông tin các đối tác cung cấp truyện.</p>
        <a href="${pageContext.request.contextPath}/quanly-ncc">Truy cập Quản lí NCC</a>
    </div>

    <div class="nav-item">
        <h2>Nhập Truyện Mới</h2>
        <p>Lập hóa đơn và ghi nhận số lượng truyện nhập từ NCC.</p>
        <a href="${pageContext.request.contextPath}/nhaptruyen">Truy cập Nhập Truyện</a>
    </div>

    <div class="nav-item">
        <h2>Thống Kê Nhà Cung Cấp</h2>
        <p>Xem báo cáo doanh thu và số lượng truyện theo NCC.</p>
        <a href="${pageContext.request.contextPath}/thongke-ncc">📈 Thống kê NCC</a>
    </div>

</div>

</body>
</html>
