<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng Nhập Quản Trị</title>
<style>
/* (Bạn có thể thêm CSS cho đẹp giống form Newsletter) */

.login-container {
	background: #fff;
	padding: 30px;
	border-radius: 8px;
	box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
	width: 350px;
	text-align: center;
}

.login-container h2 {
	margin-bottom: 20px;
	color: #333;
}

.form-group {
	margin-bottom: 15px;
	text-align: left;
}

.form-group label {
	display: block;
	margin-bottom: 5px;
	font-weight: bold;
}

.form-group input {
	width: 100%;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 4px;
	box-sizing: border-box;
}

button {
	background-color: #0b5e9e;
	color: white;
	padding: 10px 15px;
	border: none;
	border-radius: 4px;
	cursor: pointer;
	width: 100%;
	font-size: 16px;
}

button:hover {
	background-color: #09528a;
}

.error {
	color: red;
	margin-top: 15px;
	font-weight: bold;
}
</style>
</head>
<body>
	<div class="login-container">
		<h2>Đăng Nhập</h2>

		<form action="${pageContext.request.contextPath}/login" method="post">
			<div class="form-group">
				<label >Tên đăng nhập:</label>
				<input type="text" id="username" name="username"
					value="${param.username}" required>
			</div>
			<div class="form-group">
				<label >Mật khẩu:</label> <input type="password"
					id="password" name="password" required>
			</div>
			<button type="submit">Đăng Nhập</button>

			<c:if test="${not empty error}">
				<p class="error">${error}</p>
			</c:if>
		</form>
	</div>
</body>
</html>