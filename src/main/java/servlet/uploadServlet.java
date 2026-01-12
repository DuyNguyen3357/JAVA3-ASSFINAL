package servlet;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

import DAO.NewsDao;
import Entity.News;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

/**
 * Servlet implementation class uploadServlet
 */
@MultipartConfig()
@WebServlet("/uploadServlet")
public class uploadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public uploadServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		NewsDao dao = new NewsDao();

		String action = request.getParameter("action");

		if (action != null && action.equals("edit")) {
			String id = request.getParameter("id");
			News newsItem = dao.selectId(id);
			request.setAttribute("newsItem", newsItem);
		}
		List<News> newsList = dao.selectAll();
		request.setAttribute("newsList", newsList);
		String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		request.setAttribute("todayDate", today);
		request.getRequestDispatcher("/view/Upload.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action = request.getParameter("action");

		if (action != null) {
			try {
				switch (action) {
				case "create":
					createNews(request, response);
					break;
				case "update":
					updateNews(request, response);
					break;
				case "delete":
					deleteNews(request, response);
					break;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		response.sendRedirect(request.getContextPath() + "/uploadServlet");
	}

	private void deleteNews(HttpServletRequest request, HttpServletResponse response) {
		NewsDao dao = new NewsDao();
		String id = request.getParameter("id");
		dao.deleteNewsID(id);
	}

	private void updateNews(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		News news = new News();
		NewsDao dao = new NewsDao();
		news.setId(request.getParameter("id"));
		news.setTitle(request.getParameter("title"));
		news.setContent(request.getParameter("content"));
		news.setAuthor(request.getParameter("author"));
		news.setCategoryId(request.getParameter("categoryId"));
		news.setPostedDate(Date.valueOf(request.getParameter("ngayDang")));

		// 3. Xử lý Upload Ảnh (phức tạp hơn 1 chút)
		Part photoPart = request.getPart("uploadedFile");
		String fileName = photoPart.getSubmittedFileName();

		if (fileName != null && !fileName.isEmpty()) {
			// Nếu Tải ảnh mới
			String uploadPath = request.getServletContext().getRealPath("/img");
			photoPart.write(uploadPath + "/" + fileName);
			news.setImage(fileName);
		} else {
			// Nếu KHÔNG tải ảnh mới
			// Lấy lại tên ảnh cũ
			String oldImage = request.getParameter("oldImage");
			news.setImage(oldImage);
		}

		// 4. Cập nhật CSDL
		dao.updateNewsID(news);
	}

	private void createNews(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		News news = new News();
		NewsDao dao = new NewsDao();
		news.setId(request.getParameter("id"));
		news.setTitle(request.getParameter("title"));
		news.setContent(request.getParameter("content"));
		news.setAuthor(request.getParameter("author"));
		news.setCategoryId(request.getParameter("categoryId"));
		news.setPostedDate(Date.valueOf(request.getParameter("ngayDang")));

		Part part = request.getPart("uploadedFile");
		String fileName = part.getSubmittedFileName();

		if (fileName != null && !fileName.isEmpty()) {
			String dir = request.getServletContext().getRealPath("img");
			File f = new File(dir);
			if (!f.exists())
				f.mkdir();

			String path = dir + "/" + fileName;
			part.write(path);
			news.setImage(fileName);
		} else {
			news.setImage("default.jpg");
		}
		dao.insert(news);
	}
}