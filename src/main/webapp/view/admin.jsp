
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Tin Mới</title>
<link rel="stylesheet" href="/ASS/css/style.css">
</head>

<body>
	<div class="container">
		<header>
			<img src="/ASS/img/tuoitre.png" alt="">
			<div class="hi">
			<c:if test="${not empty sessionScope.user}">
    			<span>Hello,${sessionScope.user.fullname}</span>
    </c:if></div>
		</header>
		<c:url value="/adminServlet" var="url" />
		<nav>
			<a href="${url}/Home1">Trang Chủ</a>
			 <a href="${url}/Upload">Tin Tức</a>
				<a href="${url}/User">Người Dùng</a>
				<a href="${url}/Newsletter">NewSletter</a>
	<c:if test="${not empty sessionScope.user}">
    <a href="${pageContext.request.contextPath}/view/DocGia.jsp">Đăng xuất</a>
</c:if>
		</nav>

		<article>
			<jsp:include page="/${page}"></jsp:include>
		</article>
		<c:if test="${!flag}">
			<aside>
				<div class="sidebar-main-box">
					<div class="sidebar-section">
						<h2>Tin xem nhiều nhất</h2>
						<br>
						<c:forEach var="news" items="${top3ViewCount}">
							<div class="sidebar-news-item">

								<img class="sidebar-news-image"
									src="${pageContext.request.contextPath}/img/${news.image}"
									alt="Ảnh"> <a class="sidebar-news-title"
									href="${url}/ChiTiet?NewsId=${news.id}">${news.title}</a>

							</div>
						</c:forEach>
					</div>
					<div class="sidebar-section">
						<h2>Tin mới nhất</h2>
						<br>
						<c:forEach var="news" items="${top3ViewPost}">
							<div class="sidebar-news-item">

								<img class="sidebar-news-image"
									src="${pageContext.request.contextPath}/img/${news.image}"
									alt="Ảnh"> <a class="sidebar-news-title"
									href="${url}/ChiTiet?NewsId=${news.id}">${news.title}</a>

							</div>
						</c:forEach>
					</div>
					<div class="newsletter-box"><a href="${url}/NEWSLETTERS">Đăng ký nhận tin mới</a></div>
				</div>
			</aside>
		</c:if>
		<footer>
			<h4>Copyright © 2025 KiND (Italian). Powered by Duy Nguyên</h4>
		</footer>
	</div>
</body>

</html>