<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng Ký Nhận Tin</title>
<style>
.newsletter-form-container {
	background: #fff;
           padding: 25px;
           border-radius: 10px;
           box-shadow: 0 0 10px rgba(0,0,0,0.1);
           max-width: 1200px;
           margin: 30px auto;
           font-family: "Segoe UI", sans-serif;
           padding: 70px;
}

.form-group {
	margin-bottom: 15px;
}

label {
	font-weight: bold;
	color: #444;
}

input {
	width: 100%;
	padding: 8px;
	border: 1px solid #ddd;
	border-radius: 4px;
}

button {
	background-color: rgb(11, 94, 158);
	color: white;
	padding: 10px 20px;
	border: none;
	border-radius: 4px;
	cursor: pointer;
	width: 100%;
}

button:hover {
	background-color: rgb(9, 82, 138);
}

.message {
	margin-top: 10px;
	text-align: center;
}

.success {
	color: green;
}

.error {
	color: red;
}
</style>
</head>
<body>
	<div class="newsletter-form-container">
		<h2 >Đăng Ký Nhận Tin Mới</h2>
		<form action="${pageContext.request.contextPath}/news/newsletter"
			method="post">
			<div class="form-group">
				<label for="email">Email:</label> <input type="email" id="email"
					name="email" value="${param.email}" required />
			</div>
			<button type="submit">Đăng ký</button>
		</form>
	</div>
</body>
</html>