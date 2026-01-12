<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
   <meta charset="UTF-8">
   <title>Đăng Tin Mới</title>
   <style>
       .post-news {
           background: #fff;
           padding: 25px;
           border-radius: 10px;
           box-shadow: 0 0 10px rgba(0,0,0,0.1);
           max-width: 1200px;
           margin: 30px auto;
           font-family: "Segoe UI", sans-serif;
           padding: 70px;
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
       .form-group input[type="text"],
       .form-group input[type="file"],
       .form-group input[type="date"],
       .form-group select,
       .form-group textarea {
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
   <div class="post-news">
       <h2>📰 Đăng Tin Mới</h2>
       <form action="${pageContext.request.contextPath}/uploadServlet" method="post" enctype="multipart/form-data">
           <div class="form-group">
               <label for="title">ID Bài viết:</label>
               <input type="text" name="id" value="${newsItem.id}" required >
           </div>
           <div class="form-group">
               <label>ID Phóng viên:</label>
               <input type="text" name="author" value="${newsItem.author}" />
           </div>

           <div class="form-group">
               <label for="title">Tiêu đề bài viết:</label>
               <input type="text" id="title" name="title" value="${newsItem.title}" placeholder="Nhập tiêu đề..." required >
           </div>

           <div class="form-group">
               <label>Loại tin:</label>
               <select name="categoryId" required>
                   <option value="LT3" ${newsItem.categoryId == 'LT3' ? 'selected' : ''}>Công Nghệ</option>
                   <option value="LT1" ${newsItem.categoryId == 'LT1' ? 'selected' : ''}>Giải Trí</option>
                   <option value="LT2" ${newsItem.categoryId == 'LT2' ? 'selected' : ''}>Giáo Dục</option>
               </select>
           </div>

           <div class="form-group">
               <label >Ảnh minh họa:</label>
               <input type="file" name="uploadedFile">
               <input type="hidden" name="oldImage" value="${newsItem.image}" />
           </div>

           <div class="form-group">
               <label for="content">Nội dung bài viết:</label>
               <textarea id="content" name="content" rows="8" placeholder="Nhập nội dung bài viết..." required >${newsItem.content}</textarea>
           </div>

           <div class="form-group date-group">
               <label >Ngày đăng:</label>
               <input type="date" name="ngayDang"
           value="${not empty newsItem ? newsItem.postedDate : todayDate}">
           </div>

           <div class="form-group">
               <button name="action" type="submit" value="create" class="btn-submit">Create</button>
               <button name="action" type="submit" value="update" class="btn-submit">Update</button>
               <button name="action" type="reset" class="btn-submit">Reset</button>
               <button name="action" type="submit" value="delete" class="btn-submit">Delete</button>
           </div>
       </form>
       <!-- Bảng danh sách tin -->
       <h2>📋 Danh Sách Tin Đã Đăng</h2>
       <table>
           <thead>
               <tr>
                   <th>ID</th>
                   <th>Tiêu đề</th>
                   <th>Nội dung</th>
                   <th>Hình ảnh</th>
                   <th>Ngày đăng</th>
                   <th>Tác giả</th>
                   <th>Số lượt xem</th>
                   <th>Loại tin</th>
               </tr>
           </thead>
           <tbody>
                       <c:forEach var="tin" items="${newsList}">
                           <tr>
                               <td><a href="${pageContext.request.contextPath}/adminServlet/Upload?action=edit&id=${tin.id}">${tin.id}</a></td>
                               <td>${tin.title}</td>
                               <td>${tin.content}</td>
                               <td>
                                   <c:if test="${not empty tin.image}">
                                       <img src="${pageContext.request.contextPath}/img/${tin.image}" width="100">
                                   </c:if>
                               </td>
                               <td>${tin.postedDate}</td>
                               <td>${tin.author}</td>
                               <td>${tin.viewCount}</td>
                               <td>${tin.categoryId}</td>
                           </tr>
                       </c:forEach>
           </tbody>
       </table>
   </div>
</body>
</html>

