<%-- Nguồn: src/main/webapp/register.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Tạo tài khoản Nhân viên</title>
    <link rel="stylesheet" type="text/css" href="styles/register.css?v=2.0">
</head>
<body>
<div class="register-container">
    <h1>Tạo tài khoản Nhân viên</h1>

    <c:if test="${not empty errorMessage}">
        <p class="error">${errorMessage}</p>
    </c:if>

    <form action="register" class="fomr" id="form-1" method="post">
        <div class="form-group">
            <label for="hoTen">Họ và Tên</label>
            <input id="hoTen" type="text" name="hoTen" placeholder="Nhập Họ và Tên" required><br>
            <span class="form-message"></span>
        </div>

        <div class="form-group">
            <label for="chucVu">Chức vụ</label>
            <input id="chucVu" type="text" name="chucVu" placeholder="Chức vụ (ví dụ: Nhân viên kho)" required><br>
            <span class="form-message"></span>
        </div>

        <div class="form-group">
            <label for="userName">Tên đăng nhập</label>
            <input id="userName" type="text" name="userName" placeholder="Tên đăng nhập" required><br>
            <span class="form-message"></span>
        </div>

        <div class="form-group">
            <label for="password">Mật khẩu</label>
            <input id="password" type="password" name="password" placeholder="Mật khẩu" required><br>
            <span class="form-message"></span>
        </div>

        <div class="form-group">
            <label for="re-password">Nhập lại Mật khẩu</label>
            <input id="re-password" type="password" name="re-password" placeholder="Nhập lại Mật khẩu" required><br>
            <span class="form-message"></span>
        </div>

        <button type="submit">Tạo tài khoản</button>
    </form>

    <div class="login-link">
        <a href="login">Quay lại Đăng nhập</a>
    </div>
</div>
<script src="main/validator.js"></script>
<script>
    Validator({
        form: "#form-1",
        rules: [
            // Kiểm tra các trường BẮT BUỘC:
            Validator.isRequired('#hoTen'),
            Validator.isRequired('#chucVu'),
            Validator.isRequired('#userName'),
            Validator.isRequired('#password'),
            Validator.isRequired('#re-password'),


            // Kiểm tra Mật khẩu có khớp hay không:
            Validator.isConfirmed(
                '#re-password',
                () => document.querySelector('#form-1 #password').value,
                'Mật khẩu nhập lại không khớp'
            )
        ],
        onSubmit: function (data) {
            // Khi form hợp lệ, THỰC HIỆN SUBMIT form
            document.getElementById('form-1').submit();
        }
    })
</script>
</body>
</html>