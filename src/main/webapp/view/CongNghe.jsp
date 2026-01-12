<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Công Nghệ</title>
<style>
    /* Container chung cho danh sách tin */
    .news-list-container {
        width: 100%;
        margin: 20px auto; /* Căn giữa */
        font-family: Arial, sans-serif; /* Font chữ dễ đọc */
    }

    /* Container cho MỘT tin (item) */
    .news-item {
        display: flex;         /* QUAN TRỌNG: Chia 2 cột (ảnh và chữ) */
        align-items: flex-start; /* Căn lề trên */
        margin-bottom: 24px;   /* Khoảng cách giữa các tin */
    }

    /* Style cho ảnh bên trái */
    .news-image {
        width: 200px;          /* Kích thước ảnh (giống hộp "Ảnh") */
        height: 200px;
        object-fit: cover;     /* Đảm bảo ảnh vừa khung, không méo */
        margin-right: 16px;    /* Khoảng cách giữa ảnh và chữ */
        flex-shrink: 0;        /* Không co ảnh lại khi chữ quá dài */
    }

    /* Container cho nội dung chữ bên phải */
    .news-content {
        flex-grow: 1;          /* Cho phép chữ chiếm hết phần còn lại */
    }

    /* Style cho tiêu đề (H5) */
    .news-title {
        margin-top: 0;         /* Xóa margin mặc định của h5 */
        margin-bottom: 8px;
    }

    /* Style cho link tiêu đề (giống hình) */
    .news-title a {
        font-size: 1.5rem;
        font-weight: bold;
        color: #0d6efd;        /* Màu xanh dương giống trong hình */
        text-decoration: none; /* Bỏ gạch chân */
    }
    .news-title a:hover {
        text-decoration: underline; /* Thêm gạch chân khi hover */
    }

    /* Style cho đoạn trích (P) */
    .news-snippet {
        margin-bottom: 10px;
        font-size: 1.25rem;
        color: #333; /* Màu chữ nội dung */
    }

    /* Style cho metadata (Ngày đăng | Tác giả) */
    .news-meta {
        font-size: 0.85rem;
        color: #6c757d;      /* Màu xám */
    }
</style>
</head>
<body>
<c:url value="/DocGia" var="url" />
    <div class="news-list-container"> <h2>Tin Tức Công Nghệ</h2> <br>
        <div>
            <c:forEach var="news" items="${CongNgheNews}">

                <div class="news-item">

                    <img class="news-image" src="${pageContext.request.contextPath}/img/${news.image}" alt="Ảnh">

                    <div class="news-content">

                        <h5 class="news-title">
                            <a href="${url}/ChiTiet?NewsId=${news.id}">${news.title}</a>
                        </h5>

                        <p class="news-snippet">${fn:substring(news.content, 0, 100)}...</p>

                        <small class="news-meta">
                            ${news.postedDate} | ${news.author}

                        </small>

                    </div>
                </div>
                </c:forEach>

            <c:if test="${empty CongNgheNews}">
                <p>Không có tin tức nào xuất hiện trên trang chủ.</p>
            </c:if>
        </div>
    </div>
</body>
</html>