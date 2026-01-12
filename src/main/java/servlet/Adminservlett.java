package servlet;

import java.io.IOException;
import java.util.List;

import DAO.NewsDao; // Import DAO
import DAO.UserDao; // Import DAO
import Entity.News;
import Entity.User; // Import Entity
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({ "/adminServlet/Home1", "/adminServlet/Upload", "/adminServlet/User", "/adminServlet/Newsletter",
		"/adminServlet/NEWSLETTERS" })
public class Adminservlett extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public Adminservlett() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		NewsDao newsDao = new NewsDao();
		UserDao userDao = new UserDao();
		String uri = request.getRequestURI();
		String page = "";
		boolean flag = false;
		// Xử lý các trang con
		if (uri.contains("Home1")) {
			List<News> homeNews = newsDao.selectHome();
			request.setAttribute("news", homeNews);

			List<News> top3ViewCount = newsDao.selectTop3View();
			request.setAttribute("top3ViewCount", top3ViewCount);
			List<News> top3ViewPost = newsDao.selectTop3Post();
			request.setAttribute("top3ViewPost", top3ViewPost);

			page = "/view/Home1.jsp";

		} else if (uri.contains("Upload")) {
			flag = true;

			String action = request.getParameter("action");
			News newsItem = null; // Mặc định là form rỗng

			// Kiểm tra nếu đang ở chế độ Sửa
			if (action != null && action.equals("edit")) {
				String id = request.getParameter("id");
				if (id != null) {
					newsItem = newsDao.selectId(id);
				}
			}
			request.setAttribute("newsItem", newsItem); // fill lên form

			List<News> newsList = newsDao.selectAll();
			request.setAttribute("newsList", newsList); // Gửi list sang bảng

			String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
			request.setAttribute("todayDate", today);

			page = "/view/Upload.jsp";

		} else if (uri.contains("User")) {
			flag = true;
			String action = request.getParameter("action");
			User userItem = null; // Mặc định là form rỗng

			// Kiểm tra nếu đang ở chế độ Sửa
			if (action != null && action.equals("edit")) {
				String id = request.getParameter("id");
				if (id != null) {
					userItem = userDao.selectById(id);
				}
			}
			request.setAttribute("item", userItem);
			List<User> userList = userDao.selectAll();
			request.setAttribute("list", userList); // Gửi list sang bảng

			// Gửi ngày hôm nay
			String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
			request.setAttribute("todayDate", today);

			page = "/view/User.jsp";

		} else if (uri.contains("Newsletter")) {
			flag = true;
			page = "/view/newsletter.jsp";
		} else {
			flag = true;
			page = "/view/NEWSLETTERS.jsp";
		}

		request.setAttribute("page", page);
		request.setAttribute("flag", flag);
		request.getRequestDispatcher("/view/admin.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
	}
}