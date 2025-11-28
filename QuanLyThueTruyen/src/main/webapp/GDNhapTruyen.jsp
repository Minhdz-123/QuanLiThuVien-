<%-- Nguồn: src/main/webapp/GDNhapTruyen.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Giao diện Nhập Truyện Mới</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/GDNhapTruyen.css?v=4.1" />



</head>
<body>
<nav class="navbar">
    <div class="user-info">
        Xin chào <strong>${sessionScope.auth.userName}</strong><br>
        <span class="role">Chức vụ: Nhân viên</span>
    </div>
    <div class="header">
        <h2>Nhập Truyện từ Nhà Cung Cấp</h2>
    </div>
    <div class="logout">
        <form action="${pageContext.request.contextPath}/GDChinh.jsp" method="get" style="display: inline;">
            <button type="submit">Back</button>
        </form>
    </div>
</nav>
<div class="container">

    <%-- Hiển thị thông báo --%>
    <c:if test="${not empty message}"><p class="message-success">${message}</p></c:if>
    <c:if test="${not empty errorMessage}"><p class="message-error">${errorMessage}</p></c:if>

    <form id="hoaDonNhapForm" action="nhaptruyen" method="post">
        <input type="hidden" name="action" value="create">

        <div class="form-section">
            <h3>Thông tin Hóa đơn (HEADER)</h3>
            <p>
                <label for="maHDN">Mã HĐN:</label>
                <input type="text" id="maHDN" name="maHDN" required>
            </p>
            <p>
                <label for="idNCC">Nhà Cung Cấp:</label>
                <select id="idNCC" name="idNCC" required>
                    <c:forEach var="ncc" items="${listNCC}">
                        <option value="${ncc.id}">${ncc.tenNCC} (${ncc.maNCC})</option>
                    </c:forEach>
                </select>
            </p>
            <p>
                <label for="thanhToan">Đã Thanh Toán:</label>
                <input type="checkbox" id="thanhToan" name="thanhToan">
            </p>
        </div>

        <div class="form-section">
            <h3>Chi tiết Truyện Nhập (BODY)</h3>

            <button type="button" onclick="themDongTruyen()">+ Thêm Truyện</button>
            <table id="chiTietTable">
                <thead>
                <tr>
                    <th style="width: 20%;">Mã Truyện</th>
                    <th style="width: 30%;">Tên Truyện</th>
                    <th style="width: 15%;">Số Lượng</th>
                    <th style="width: 15%;">Giá Nhập</th>
                    <th style="width: 15%;">Thành Tiền</th>
                    <th style="width: 5%;">Xóa</th>
                </tr>
                </thead>
                <tbody>

                </tbody>
            </table>

            <p style="text-align: right; font-weight: bold; margin-top: 15px;">
                Tổng Tiền Hóa Đơn: <span id="displayTongTien">0</span> VNĐ
                <input type="hidden" id="tongTienInput" name="tongTien" value="0">
            </p>
        </div>

        <button type="submit" class="btn">Lưu Hóa Đơn Nhập</button>
    </form>
</div>
<%-- Bắt đầu: Khối hiển thị Danh sách Hóa Đơn Nhập --%>
<div class="form-section" style="margin-top: 40px;">
    <h3>Danh sách Hóa Đơn Nhập Gần Đây</h3>

    <table class="list-table">
        <thead>
        <tr>
            <th style="width: 15%;">Mã HĐN</th>
            <th style="width: 25%;">Nhà Cung Cấp</th>
            <th style="width: 15%;">Tổng Tiền</th>
            <th style="width: 15%;">Ngày Nhập</th>
            <th style="width: 15%;">Người Nhập</th>
            <th style="width: 15%;">Trạng thái TT</th>
            <th>Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${not empty listHDN}">
                <c:forEach var="hdn" items="${listHDN}">
                    <tr>
                        <td>${hdn.maHDN}</td>


                        <td>ID NCC: ${hdn.idNhaCungCap}</td>

                        <td>${hdn.tongTien}</td>
                        <td>${hdn.ngayNhap}</td>


                        <td>ID NV: ${hdn.idNhanVien}</td>

                        <td>
                            <c:choose>
                                <c:when test="${hdn.trangThaiThanhToan}">Đã Thanh Toán</c:when>
                                <c:otherwise>Chưa Thanh Toán</c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a href="xemchitiet?id=${hdn.id}">Chi tiết</a>
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="7">Chưa có Hóa Đơn Nhập nào được tạo.</td>
                </tr>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>
<%-- Kết thúc: Khối hiển thị Danh sách Hóa Đơn Nhập --%>
<script>

    const listTruyenJSON = [
        <c:forEach var="truyen" items="${listTruyen}" varStatus="status">
        {
            maTruyen: "${truyen.maTruyen}",
            tenTruyen: "${truyen.tenTruyen}",
            giaBanGoiY: ${truyen.giaThue}
        }${!status.last ? "," : ""}
        </c:forEach>
    ];

    let rowCount = 0;

    function themDongTruyen() {
        rowCount++;
        const tableBody = document.querySelector("#chiTietTable tbody");
        const newRow = tableBody.insertRow();
        newRow.id = `row-${rowCount}`;


        newRow.insertCell(0).innerHTML =
            `<input type="text" name="maTruyen" onchange="capNhatTen(this, ${rowCount})" style="width:100%;" required>`;


        newRow.insertCell(1).innerHTML = `<span id="tenTruyen-${rowCount}"></span>`;


        newRow.insertCell(2).innerHTML =
            `<input type="number" name="soLuong" value="1" min="1" onchange="tinhThanhTien(${rowCount})" style="width:100%;" required>`;


        newRow.insertCell(3).innerHTML =
            `<input type="number" name="giaNhap" value="0" min="0" onchange="tinhThanhTien(${rowCount})" style="width:100%;" required>`;


        newRow.insertCell(4).innerHTML = `<span id="thanhTien-${rowCount}">0</span>`;


        newRow.insertCell(5).innerHTML = `<button type="button" onclick="xoaDong(${rowCount})">X</button>`;

        tinhTongTien();
    }


    function capNhatTen(inputElement, rowIndex) {
        const maTruyen = inputElement.value.trim();
        const row = document.getElementById(`row-${rowIndex}`);
        const tenTruyenSpan = document.getElementById(`tenTruyen-${rowIndex}`);
        const giaNhapInput = row.querySelector('input[name="giaNhap"]');

        if (maTruyen === "") {
            tenTruyenSpan.textContent = "";
            giaNhapInput.value = 0;
            tinhThanhTien(rowIndex);
            return;
        }


        const truyen = listTruyenJSON.find(t => t.maTruyen === maTruyen);

        if (truyen) {
            tenTruyenSpan.textContent = truyen.tenTruyen;


            if (parseFloat(giaNhapInput.value) === 0) {

                giaNhapInput.value = truyen.giaNhap || 0;
            }
        } else {
            tenTruyenSpan.textContent = "Không tìm thấy";
            giaNhapInput.value = 0;
        }

        tinhThanhTien(rowIndex);
    }

    function tinhThanhTien(rowIndex) {
        const row = document.getElementById(`row-${rowIndex}`);
        if (!row) return;

        const soLuongInput = row.querySelector('input[name="soLuong"]');
        const giaNhapInput = row.querySelector('input[name="giaNhap"]');
        const thanhTienSpan = document.getElementById(`thanhTien-${rowIndex}`);

        const soLuong = parseInt(soLuongInput.value) || 0;
        const giaNhap = parseFloat(giaNhapInput.value) || 0;

        thanhTienSpan.textContent = (soLuong * giaNhap).toLocaleString('vi-VN');

        tinhTongTien();
    }

    function xoaDong(rowIndex) {
        const row = document.getElementById(`row-${rowIndex}`);
        if (row) {
            row.remove();
            tinhTongTien();
        }
    }

    function tinhTongTien() {
        let tongTien = 0;
        document.querySelectorAll("#chiTietTable tbody tr").forEach(row => {
            const soLuong = parseInt(row.querySelector('input[name="soLuong"]').value) || 0;
            const giaNhap = parseFloat(row.querySelector('input[name="giaNhap"]').value) || 0;
            tongTien += soLuong * giaNhap;
        });
        document.getElementById('displayTongTien').textContent = tongTien.toLocaleString('vi-VN');
        document.getElementById('tongTienInput').value = tongTien;
    }

    document.addEventListener("DOMContentLoaded", themDongTruyen);
</script>


</body>
</html>