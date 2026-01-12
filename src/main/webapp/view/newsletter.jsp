<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lí bản tin</title>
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
		<h2>Quản lí Bản tin</h2>
		<form action="${pageContext.request.contextPath}/UserServlet"
			method="post">
			<div class="form-group">
				<label for="title">Email:</label> <input type="text"
					name="email" value="${item.email}" required>
			</div>
			<div class="form-group">
				<label>Trạng thái:</label>
				<input name=enabled value="true" type="radio" ${item.Enabled ? 'checked' : ''}>true
				<input name=enabled value="false" type="radio" ${item.Enabled ? '' : 'checked'}>false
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
					<th>Email</th>
					<th>Trạng thái</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="us" items="${list}">
					<tr>
                               <td><a href="${pageContext.request.contextPath}/adminServlet/User?action=edit&id=${us.id}">${us.id}</a></td>
						<td>${us.fullname}</td>
						<td>${us.birthday}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>

