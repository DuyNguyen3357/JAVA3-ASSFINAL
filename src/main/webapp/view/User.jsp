<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lí Người Dùng</title>
<style>
.post-news {
	background: #fff;
	padding: 100px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
	max-width: 1200px;
	margin: 30px auto;
	font-family: "Segoe UI", sans-serif;
}

.post-news h2 {
	text-align: center;
	color: #e74c3c;
	margin-bottom: 25px;
}

.form-group {
	margin-bottom: 15px;
}

.form-group label {
	display: block;
	font-weight: bold;
	margin-bottom: 6px;
}

.form-group input[type="text"], .form-group input[type="file"],
	.form-group input[type="password"], .form-group input[type="date"],
	.form-group select, .form-group textarea {
	width: 100%;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 6px;
	box-sizing: border-box;
	font-size: 15px;
}

.btn-submit {
	background-color: #3498db;
	color: white;
	border: none;
	padding: 10px 20px;
	border-radius: 6px;
	cursor: pointer;
	margin-right: 10px;
}

.btn-submit:hover {
	background-color: #2980b9;
}

.date-group {
	position: relative;
}

.date-group input[type="date"] {
	padding-right: 35px;
	cursor: pointer;
}

.date-group::after {
	position: absolute;
	right: 10px;
	top: 50%;
	transform: translateY(-50%);
	pointer-events: none;
	font-size: 18px;
	opacity: 0.6;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 30px;
}

th, td {
	border: 1px solid #ccc;
	padding: 10px;
	text-align: center;
}

thead {
	background-color: #3498db;
	color: white;
}
</style>
</head>
<body>
<c:url var="path" value="/UserServlet" />
	<div class="post-news">
		<h2>Quản lí người dùng</h2>
		<form action="${pageContext.request.contextPath}/UserServlet"
			method="post">
			<div class="form-group">
				<label for="title">ID Người Dùng:</label> <input type="text"
					name="id" value="${item.id}" required>
			</div>
			<div class="form-group">
				<label>Họ Và tên:</label> <input type="text" name="fullname"
					value="${item.fullname}" />
			</div>

			<div class="form-group">
				<label >Mật Khẩu:</label> <input type="password"
					name="password" value="${item.password}" placeholder="Nhập mật khẩu"
					required>
			</div>
			<div class="form-group">
				<label>Sinh nhật:</label> <input type="date" name="birthday"
					value="${not empty item ? item.birthday : todayDate}">
			</div>

			<div class="form-group">
				<label>Giới tính:</label>
				<input name=gender value="true" type="radio" ${item.gender ? 'checked' : ''}>nam
				<input name=gender value="false" type="radio" ${item.gender ? '' : 'checked'}>nữ
			</div>

			<div class="form-group">
				<label>Số Điện Thoại:</label> <input type="text" name="mobile"
					value="${item.mobile}" />
			</div>

			<div class="form-group">
				<label>Email:</label> <input type="text" name="email"
					value="${item.email}" />
			</div>

			<div class="form-group">
				<label>Vai Trò:</label> <select name="role" required>
					<option value="true"
						${item.role ? 'selected' : ''}>Admin</option>
					<option value="false"
						${item.role ? '' : 'selected'}>PV</option>
				</select>
			</div>

			<div class="form-group">
				<button formaction="${path}/create">Create</button>
				<button formaction="${path}/update">Update</button>
				<button formaction="${path}/delete">Delete</button>
				<button formaction="${path}/reset" type="reset">Reset</button>
			</div>
		</form>
		<!-- Bảng danh sách tin -->
		<h2>📋 Danh sách người dùng</h2>
		<table>
			<thead>
				<tr>
					<th>ID</th>
					<th>Họ Và Tên</th>
					<th>Sinh Nhật</th>
					<th>Giới Tính</th>
					<th>Số Điện Thoại</th>
					<th>Email</th>
					<th>Chức Năng</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="us" items="${list}">
					<tr>
                               <td><a href="${pageContext.request.contextPath}/adminServlet/User?action=edit&id=${us.id}">${us.id}</a></td>
						<td>${us.fullname}</td>
						<td>${us.birthday}</td>
						<td>${us.gender?"Nam":"Nữ"}</td>
						<td>${us.mobile}</td>
						<td>${us.email}</td>
						<td>${us.role?"Admin":"PV"}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>

