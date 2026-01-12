<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>${ChiTiet.title}</title>
<style>
.detail-container {
	font-family: Arial, sans-serif;
	padding: 70px; /* Thêm chút đệm */
}

.detail-title {
	font-size: 2.5rem; /* Cỡ chữ to, rõ ràng */
	font-weight: bold;
	color: #333;
	margin-top: 0;
	margin-bottom: 20px;
	line-height: 1.3;
}

.detail-image {
	float: left; /* Thả ảnh sang bên trái */
	width: 400px; /* Cố định chiều rộng ảnh*/
	margin-right: 20px; /* Khoảng cách với chữ bên phải */
	margin-bottom: 10px; /* Khoảng cách với chữ bên dưới */
	border-radius: 5px;
}

.detail-content {
	font-size: 1.5rem; /* Cỡ chữ to  */
	line-height: 1.7; /* Giãn dòng */
	color: #222;
	text-align: justify; /* Căn đều 2 lề */
}

.detail-meta {
	float: right; /* Đẩy sang phải */
	margin-top: 5px; /* Khoảng cách với nội dung */
	font-style: italic; /* Chữ nghiêng */
	font-weight: bold;
	color: #555;
	font-size: 1.5rem;
}
</style>
</head>
<body>
	<div class="detail-container">

		<h1 class="detail-title">${ChiTiet.title}</h1>

		<img class="detail-image"
			src="${pageContext.request.contextPath}/img/${ChiTiet.image}"
			alt="${ChiTiet.title}">

		<div class="detail-content">${ChiTiet.content}</div>

		<div class="detail-meta">${ChiTiet.postedDate} |
			${ChiTiet.author}</div>
<br><br><br>
		<h2>Tin cùng loại</h2> <br>
		<c:url value="/DocGia" var="url" />
		<c:forEach var="news" items="${Category}">
			<div class="sidebar-news-item">

				<img class="sidebar-news-image"
					src="${pageContext.request.contextPath}/img/${news.image}"
					alt="Ảnh"> <a class="sidebar-news-title"
					href="${url}/ChiTiet?NewsId=${news.id}">${news.title}</a>
			</div>
		</c:forEach>
	</div>
</body>
</html>