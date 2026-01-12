package servlet;

import java.io.IOException;
import java.util.List;

import DAO.NewsDao;
import Entity.News;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class DocGiaServlet
 */
@WebServlet({ "/DocGia/Home1", "/DocGia/CongNghe", "/DocGia/GiaiTri", "/DocGia/GiaoDuc", "/DocGia/DangNhap",
		"/DocGia/ChiTiet", "/DocGia/NEWSLETTERS" })
public class DocGiaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */

	public DocGiaServlet() {

		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		NewsDao dao = new NewsDao();
		String uri = request.getRequestURI();
		String page = "";
		boolean flag = false;
//		Loại tin
		if (uri.contains("Home1")) {
			List<News> newsList = dao.selectHome();
			request.setAttribute("news", newsList);
			page = "/Home1.jsp";
		} else if (uri.contains("CongNghe")) {
			List<News> CongNgheNews = dao.selectByCategoryId("LT3");
			request.setAttribute("CongNgheNews", CongNgheNews);
			page = "/CongNghe.jsp";
		} else if (uri.contains("GiaiTri")) {
			List<News> GiaiTriNews = dao.selectByCategoryId("LT1");
			request.setAttribute("GiaiTriNews", GiaiTriNews);
			page = "/GiaiTri.jsp";
		} else if (uri.contains("GiaoDuc")) {
			List<News> GiaoDucNews = dao.selectByCategoryId("LT2");
			request.setAttribute("GiaoDucNews", GiaoDucNews);
			page = "/GiaoDuc.jsp";
		} else if (uri.contains("DangNhap")) {
			flag = true;
			page = "/DangNhap.jsp";
		} else if (uri.contains("ChiTiet")) {
//			CHI TIẾT NEWS
			flag = true;
			String id = request.getParameter("NewsId");
			News ChiTiet = dao.selectId(id);
			String categoryid = ChiTiet.getCategoryId();
			List<News> Category = dao.selectCategory(categoryid, id);
			request.setAttribute("Category", Category);
			request.setAttribute("ChiTiet", ChiTiet);
			page = "/ChiTiet.jsp";
		} else {
			flag = true;
			page = "/NEWSLETTERS.jsp";
		}
		/* TOPVIEW */
		request.setAttribute("flag", flag);
		if (!flag) {
			List<News> top3ViewCount = dao.selectTop3View();
			request.setAttribute("top3ViewCount", top3ViewCount);
			List<News> top3ViewPost = dao.selectTop3Post();
			request.setAttribute("top3ViewPost", top3ViewPost);
		}

		request.setAttribute("page", page);
		request.getRequestDispatcher("/view/DocGia.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
