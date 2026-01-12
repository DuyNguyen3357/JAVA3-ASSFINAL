package servlet;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.SqlDateConverter;

import DAO.UserDao;
import Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet({ "/UserServlet", "/UserServlet/create", "/UserServlet/update", "/UserServlet/delete" })
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UserServlet() {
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
		request.getRequestDispatcher("/view/User.jsp").forward(request, response);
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

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User form = new User();
		try {
			SqlDateConverter dateConverter = new SqlDateConverter(null);
			dateConverter.setPattern("yyyy-MM-dd");
			ConvertUtils.register(dateConverter, java.sql.Date.class);
			BeanUtils.populate(form, req.getParameterMap());
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
		UserDao dao = new UserDao();
		String path = req.getServletPath();
		String action = req.getParameter("action");

		if (action != null && action.equals("edit")) {
			String id = req.getParameter("id");
			form = dao.selectById(id);
		} else if (path.contains("create")) {
			dao.insert(form);
			form = new User();

		} else if (path.contains("update")) {
			dao.update(form);

		} else if (path.contains("delete")) {
			dao.delete(form.getId());
			form = new User();

		} else {
			form = new User();
		}

		String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
		req.setAttribute("todayDate", today);
		req.setAttribute("item", form);
		List<User> list = dao.selectAll();
		req.setAttribute("list", list);
		req.getRequestDispatcher("/view/User.jsp").forward(req, resp);
	}
}
