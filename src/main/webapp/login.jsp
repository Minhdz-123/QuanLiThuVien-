<%-- Nguồn: src/main/webapp/login.jsp (Phiên bản đã sửa lỗi) --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Đăng nhập - Hệ thống Quản lý Truyện</title>
    <link rel="stylesheet" type="text/css" href="styles//login.css?v=2.0">
</head>
<body>
<div class="login-container">
    <h1>Đăng nhập</h1>

    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <form action="login" method="post" id="form-2">

        <div class="form-group">
            <label for="userName">Tên đăng nhập</label>
            <input id="username" type="text" name="username" placeholder="Tên đăng nhập (admin)">
            <span class="form-message"></span>
        </div>

        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input id="password" type="password" name="password" placeholder="Mật khẩu (admin123)">
            <span class="form-message"></span>
        </div>

        <button type="submit">Đăng nhập</button>
    </form>

    <div class="register-link">
        <a href="register">Tạo tài khoản nhân viên mới</a>
    </div>
</div>
<script src="main//validator.js"></script>

<script>
    Validator({
        form: '#form-2',
        rules: [
            Validator.isRequired('#username'),
            Validator.isRequired('#password'),
        ],
        onSubmit: function (data) {

            document.getElementById('form-2').submit();
        }
    })
</script>
</body>
</html>
