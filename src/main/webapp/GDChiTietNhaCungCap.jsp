<%-- File: src/main/webapp/GDChiTietNhaCungCap.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>Chi tiết Nhà Cung Cấp: ${nhaCungCap.tenNCC}</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding-top: 20px;
        }

        .container {
            width: 90%;
            max-width: 1000px;
            margin: 160px auto 40px auto;
            padding: 30px;
            background-color: #fff;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            border-radius: 10px;
        }

        /* --- Header --- */
        h2 {
            color: #0056b3;
            border-bottom: 3px solid #e0e0e0;
            padding-bottom: 15px;
            margin-bottom: 25px;
            font-size: 1.8em;
            font-weight: 600;
        }

        /* --- Detail Card (Thông tin NCC) --- */
        .detail-card {
            border: none;
            padding: 25px;
            border-radius: 8px;
            margin-bottom: 30px;
            background-color: #e6f2ff;
            border-left: 5px solid #007bff;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
        }

        .detail-card h3 {
            margin-top: 0;
            color: #007bff;
            font-size: 1.5em;
            padding-bottom: 10px;
            border-bottom: 1px dashed #cce0ff;
        }

        .detail-card p {
            margin: 8px 0;
            color: #333;
        }

        .detail-card strong {
            font-weight: 700;
            min-width: 100px;
            display: inline-block;
        }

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

        .data-table th {
            background-color: #495057;
            color: white;
            padding: 12px 15px;
            text-align: left;
            font-weight: 600;
        }

        .data-table td {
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
            background-color: #e2f0ff;
        }


        .data-table td:nth-child(3) {
            text-align: right;
            font-size: 1.05em;
            color: #28a745;
        }

        .data-table th:nth-child(3) {
            text-align: right;
        }

        .data-table td:last-child a {
            color: #007bff;
            text-decoration: none;
            font-weight: 600;
            padding: 5px 10px;
            border: 1px solid #007bff;
            border-radius: 4px;
            transition: all 0.2s;
            display: inline-block;
        }

        .data-table td:last-child a:hover {
            background-color: #007bff;
            color: white;
            text-decoration: none;
        }

        .data-table tbody tr td[colspan="5"] {
            background-color: #fff3cd;
            color: #856404;
            font-weight: 500;
            padding: 20px;
            border-radius: 0 0 6px 6px;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Thông tin chi tiết Nhà Cung Cấp</h2>
    <div class="back" style="text-align: right; margin-bottom: 20px;">
        <form action="${pageContext.request.contextPath}/thongke-ncc" method="get">
            <button type="submit"
                    style="padding: 8px 16px; background: #007bff; color: white;
                       border: none; border-radius: 5px; cursor: pointer;">
                ⬅ Quay lại
            </button>
        </form>
    </div>


    <div class="detail-card">
        <h3>${nhaCungCap.tenNCC} (${nhaCungCap.maNCC})</h3>
        <p><strong>Địa chỉ:</strong> ${nhaCungCap.diaChi}</p>
        <p><strong>Điện thoại:</strong> ${nhaCungCap.sdt}</p>
        <p><strong>Email:</strong> ${nhaCungCap.email}</p>
        <p><strong>Trạng thái:</strong>
            <c:choose>
                <c:when test="${nhaCungCap.trangThai}">🟢 Đang hoạt động</c:when>
                <c:otherwise> Ngừng hợp tác</c:otherwise>
            </c:choose>
        </p>
    </div>

    <div class="form-section">
        <h3>🧾 Lịch sử Hóa đơn Nhập</h3>
        <table class="data-table">
            <thead>
            <tr>
                <th style="width: 15%;">Mã HĐN</th>
                <th style="width: 25%;">Ngày Nhập</th>
                <th style="width: 20%;">Tổng Tiền</th>
                <th style="width: 20%;">Trạng thái TT</th>
                <th style="width: 20%;">Thao tác</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="hdn" items="${lichSuNhap}">
                <tr>
                    <td>${hdn.maHDN}</td>
                    <td><fmt:formatDate value="${hdn.ngayNhap}" pattern="dd/MM/yyyy HH:mm"/></td>
                    <td style="font-weight: bold;">
                        <fmt:formatNumber value="${hdn.tongTien}" type="currency" currencyCode="VND"
                                          maxFractionDigits="0"/> VNĐ
                    </td>
                    <td>
                        <c:choose>
                            <c:when test="${hdn.trangThaiThanhToan}"> Đã Thanh Toán</c:when>
                            <c:otherwise> Chưa Thanh Toán</c:otherwise>
                        </c:choose>
                    </td>
                    <td><a href="hdn-chitiet?id=${hdn.id}">Xem Chi tiết</a></td>
                </tr>
            </c:forEach>
            <c:if test="${empty lichSuNhap}">
                <tr>
                    <td colspan="5" style="text-align: center;">Chưa có Hóa đơn Nhập nào từ Nhà Cung Cấp này.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>