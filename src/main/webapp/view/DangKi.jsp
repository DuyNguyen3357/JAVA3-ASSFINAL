<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style >
.fo {
	padding: 50px;
	border-radius: 5px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	width: 200px;
	height: auto;
	text-align: center;
	align-items: center;
}
.group {
   margin-bottom: 15px;
   text-align: left;
}
</style>
</head>
<body>
	<div class="fo">
		<form action="">
			<div class="group">
				<label>Tài khoản:</label> <input type="text" name="name">
			</div>
			<div class="group">
				<label>Email:</label> <input type="email" name="email">
			</div>
			<div class="group">
				<label>Mật khẩu:</label> <input type="password" name="pw">
			</div>
			<div class="group">
				<label>Xác nhận mật khẩu:</label> <input type="password" name="repw">
			</div>
			<div class="group">
				<button type="submit" name="dangki">Đăng Ký</button>
			</div>
			<div class="group">
				<a href="Home.jsp" >Quay lại trang chủ</a>
			</div>
		</form>
	</div>
</body>
</html>