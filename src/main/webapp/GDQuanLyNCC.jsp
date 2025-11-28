<%-- Nguồn: src/main/webapp/GDQuanLyNCC.jsp (Hoàn chỉnh) --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Quản lý Thông tin Nhà Cung Cấp</title>
    <link rel="stylesheet" type="text/css" href="styles/GDQuanLyNCC.css?v=3.0">
</head>
<body>

<div class="title">
    <h1>Quản lý Thông tin Nhà Cung Cấp</h1>
</div>
<%-- Hiển thị thông báo từ Controller --%>
<c:if test="${not empty message}">
    <p class="message-success">${message}</p>
</c:if>
<nav class="navbar">
    <div class="user-info">
        Xin chào <strong>${sessionScope.auth.userName}</strong><br>
        <span class="role">Chức vụ: Nhân viên</span>
    </div>
    <div class="header">
        <h1>Cập nhật Nhà Cung Cấp ID: ${nccEdit.id}</h1>
    </div>
    <div class="logout">
        <form action="${pageContext.request.contextPath}/GDChinh.jsp" method="get" style="display: inline;">
            <button type="submit">Back</button>
        </form>
    </div>
</nav>
<div class="form-container">
    <c:choose>
        <%-- 1. Form Sửa (Khi Controller gửi nccEdit) --%>
        <c:when test="${nccEdit != null}">

            <form action="quanly-ncc" method="post">
                <input type="hidden" name="action" value="capnhat">
                <input type="hidden" name="id" value="${nccEdit.id}">

                <label>Mã NCC:</label><br>
                <input type="text" name="inMaNCC" value="${nccEdit.maNCC}" required><br>

                <label>Tên NCC:</label><br>
                <input type="text" name="inTenNCC" value="${nccEdit.tenNCC}" required><br>

                <label>Địa chỉ:</label><br>
                <input type="text" name="inDiaChi" value="${nccEdit.diaChi}"><br>

                <label>Số điện thoại:</label><br>
                <input type="text" name="inSoDienThoai" value="${nccEdit.sdt}"><br>

                <label>Email:</label><br>
                <input type="text" name="email" value="${nccEdit.email}"><br>

                <label>Trạng thái:</label>

                <input type="checkbox" name="trangThai" <c:if test="${nccEdit.trangThai}">checked</c:if>><br><br>

                <button type="submit">Cập nhật</button>
                <a href="quanly-ncc" style="margin-left: 10px;">Hủy (Thêm mới)</a>
            </form>
        </c:when>

        <%-- 2. Form Thêm  --%>
        <c:otherwise>
            <h3>Thêm mới Nhà Cung Cấp</h3>
            <form action="quanly-ncc" method="post">
                <input type="hidden" name="action" value="them">

                <label>Mã NCC:</label><br>
                <input type="text" name="inMaNCC" required><br>

                <label>Tên NCC:</label><br>
                <input type="text" name="inTenNCC" required><br>

                <label>Địa chỉ:</label><br>
                <input type="text" name="inDiaChi"><br>

                <label>Số điện thoại:</label><br>
                <input type="text" name="inSoDienThoai"><br>

                <label>Email:</label><br>
                <input type="text" name="email"><br>


                <input type="hidden" name="trangThai" value="on">

                <button type="submit">Lưu</button>
            </form>
        </c:otherwise>
    </c:choose>
</div>

<hr>

<h3>Danh sách Nhà Cung Cấp</h3>
<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Mã NCC</th>
        <th>Tên NCC</th>
        <th>Địa chỉ</th>
        <th>Số điện thoại</th>
        <th>Email</th>
        <th>Trạng thái</th>
        <th>Hành động</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="ncc" items="${dsNCC}">
        <tr>
            <td>${ncc.id}</td>
            <td>${ncc.maNCC}</td>
            <td>${ncc.tenNCC}</td>
            <td>${ncc.diaChi}</td>
            <td>${ncc.sdt}</td>
            <td>${ncc.email}</td>
            <td>${ncc.trangThai ? "Hoạt động" : "Ngừng hoạt động"}</td>
            <td>
                    <%-- Link Sửa --%>
                <a href="quanly-ncc?action=edit&id=${ncc.id}">Sửa</a>

                    <%-- Link Xóa (Gọi action=delete) --%>
                <a href="quanly-ncc?action=delete&id=${ncc.id}"
                   onclick="return confirm('Bạn có chắc chắn muốn xóa NCC ${ncc.tenNCC} không?');">Xóa</a>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty dsNCC}">
        <tr>
            <td colspan="8">Không có Nhà cung cấp nào trong hệ thống.</td>
        </tr>
    </c:if>
    </tbody>
</table>

</body>
</html>