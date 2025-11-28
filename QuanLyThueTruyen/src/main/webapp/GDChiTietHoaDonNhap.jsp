<%-- File: src/main/webapp/GDChiTietHoaDonNhap.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>Chi tiết Hóa đơn Nhập: ${hoaDonNhap.maHDN}</title>
    <style>

        body {
            font-family: Arial, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding-top: 20px;
        }

        .container {
            width: 90%;
            max-width: 900px;
            margin: 160px auto 40px auto;

            padding: 30px;
            background-color: #fff;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            border-radius: 10px;
        }

        /* --- Header Chung --- */
        h2 {
            color: #00796b; /* Màu Teal (Xanh ngọc) */
            border-bottom: 3px solid #e0e0e0;
            padding-bottom: 15px;
            margin-bottom: 25px;
            font-size: 1.8em;
            font-weight: 600;
        }

        /* --- Detail Card (Header Hóa đơn) --- */
        .detail-card {
            border: none;
            padding: 25px;
            border-radius: 8px;
            margin-bottom: 30px;
            background-color: #e0f2f1; /* Nền xanh Teal nhạt */
            border-left: 5px solid #00796b;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
        }

        .detail-card h3 {
            margin-top: 0;
            color: #00796b;
            font-size: 1.5em;
            padding-bottom: 10px;
            border-bottom: 1px dashed #b2dfdb;
        }

        .detail-card p {
            margin: 8px 0;
            color: #333;
        }

        .detail-card strong {
            font-weight: 700;
            min-width: 150px;
            display: inline-block;
        }

        .detail-card hr {
            border: 0;
            height: 1px;
            background-color: #b2dfdb;
            margin: 15px 0;
        }

        /* Tô đậm tổng tiền ở header */
        .detail-card p:last-child {
            font-size: 1.3em !important;
            font-weight: bold;
            color: #e53935 !important; /* Màu đỏ nổi bật */
        }

        /* --- Detail Table (Chi tiết Truyện) --- */
        .form-section h3 {
            color: #495057;
            margin-bottom: 15px;
            font-size: 1.4em;
            font-weight: 600;
        }

        .data-table {
            width: 100%;
            border-collapse: collapse;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            border-radius: 6px;
            overflow: hidden;
        }

        .data-table thead th {
            background-color: #495057; /* Header màu xám đậm */
            color: white;
            padding: 12px 15px;
            text-align: left;
            font-weight: 600;
        }

        .data-table tbody td {
            padding: 10px 15px;
            border-bottom: 1px solid #e9ecef;
            color: #333;
            vertical-align: middle;
            background-color: #fff;
        }

        .data-table tbody tr:nth-child(even) {
            background-color: #f8f9fa;
        }

        .data-table tbody tr:hover {
            background-color: #e3f2fd; /* Màu xanh nhạt */
        }

        /* Căn phải cho các cột số/tiền */
        .data-table th:nth-child(3), .data-table td:nth-child(3),
        .data-table th:nth-child(4), .data-table td:nth-child(4),
        .data-table th:nth-child(5), .data-table td:nth-child(5) {
            text-align: right;
        }

        .data-table td:nth-child(5) { /* Thành Tiền */
            font-weight: bold;
            color: #1a7a24;
        }

        /* --- Total Row (Footer) --- */
        .total-row {
            font-weight: bold;
            background-color: #004d40; /* Nền xanh Teal đậm */
            color: white;
        }

        .total-row td {
            padding: 15px;
            border: none;
            font-size: 1.15em;
            text-align: right;
        }

        /* Link Quay lại */
        .container p a {
            color: #00796b;
            text-decoration: none;
            font-weight: 600;
            border: 1px solid #00796b;
            padding: 8px 15px;
            border-radius: 5px;
            transition: background-color 0.3s;
        }

        .container p a:hover {
            background-color: #00796b;
            color: white;
        }

    </style>
</head>
<body>
<div class="container">
    <h2>Chi tiết Hóa đơn Nhập</h2>

    <%-- Phần Header Hóa đơn --%>
    <div class="detail-card">
        <h3>Thông tin chung (Mã HĐN: ${hoaDonNhap.maHDN})</h3>
        <p><strong>Ngày Nhập:</strong> <fmt:formatDate value="${hoaDonNhap.ngayNhap}" pattern="dd/MM/yyyy HH:mm"/></p>


        <p><strong>ID Nhà Cung Cấp:</strong> ${hoaDonNhap.idNhaCungCap}</p>
        <p><strong>ID Nhân Viên Nhập:</strong> ${hoaDonNhap.idNhanVien}</p>

        <p><strong>Trạng thái Thanh Toán:</strong>
            <c:choose>
                <c:when test="${hoaDonNhap.trangThaiThanhToan}">✅ Đã Thanh Toán</c:when>
                <c:otherwise>❌ Chưa Thanh Toán</c:otherwise>
            </c:choose>
        </p>
        <hr>
        <p style="font-size: 1.2em; font-weight: bold; color: #00796b;">
            Tổng Tiền Hóa Đơn: <fmt:formatNumber value="${hoaDonNhap.tongTien}" type="currency" currencyCode="VND"
                                                 maxFractionDigits="0"/> VNĐ
        </p>
    </div>

    <%-- Phần Body: Chi tiết Truyện --%>
    <div class="form-section">
        <h3>Chi tiết Truyện đã nhập</h3>
        <table class="data-table">
            <thead>
            <tr>
                <th style="width: 5%;">STT</th>
                <th style="width: 40%;">Tên Truyện</th>
                <th style="width: 15%;">Số Lượng</th>
                <th style="width: 20%;">Giá Nhập (VNĐ)</th>
                <th style="width: 20%;">Thành Tiền (VNĐ)</th>
            </tr>
            </thead>
            <tbody>
            <c:set var="stt" value="1"/>
            <c:forEach var="ct" items="${chiTietList}">
                <tr>
                    <td>${stt}</td>
                    <td>${ct.tenTruyen}</td>
                    <td><fmt:formatNumber value="${ct.soLuongNhap}" maxFractionDigits="0"/></td>
                    <td><fmt:formatNumber value="${ct.giaNhap}" maxFractionDigits="0"/></td>
                    <td><fmt:formatNumber value="${ct.thanhTien}" maxFractionDigits="0"/></td>
                </tr>
                <c:set var="stt" value="${stt + 1}"/>
            </c:forEach>
            <c:if test="${empty chiTietList}">
                <tr>
                    <td colspan="5" style="text-align: center;">Hóa đơn không có chi tiết.</td>
                </tr>
            </c:if>
            </tbody>
            <tfoot>
            <tr class="total-row">
                <td colspan="4" style="text-align: right;">TỔNG CỘNG:</td>
                <td><fmt:formatNumber value="${hoaDonNhap.tongTien}" maxFractionDigits="0"/> VNĐ</td>
            </tr>
            </tfoot>
        </table>
    </div>

    <p style="margin-top: 20px;"><a href="javascript:history.back()">↩ Quay lại</a></p>
</div>
</body>
</html>