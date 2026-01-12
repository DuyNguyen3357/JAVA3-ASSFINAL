package servlet;

import java.io.IOException;

import DAO.UserDao;
import Entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/view/login.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String user = request.getParameter("username");
		String password = request.getParameter("password");

		UserDao dao = new UserDao();
		User us = dao.checkLogin(user, password);

		if (us != null) {

			// tạo session
			HttpSession session = request.getSession();

			// Session sẽ giữ thông tin user
			session.setAttribute("user", us);
			response.sendRedirect(request.getContextPath() + "/adminServlet/Home1");

		} else {

			request.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
			request.getRequestDispatcher("/view/login.jsp").forward(request, response);
		}
	}
}