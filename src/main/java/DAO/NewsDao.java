package DAO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Entity.News;
import Utils.Jdbc;

public class NewsDao {
//	Truy vấn tất cả bản tin có thuộc tính home bằng true
	private String selectHome = "SELECT * FROM NEWS WHERE HOME=1";

	public List<News> selectHome() {
		List<News> list = new ArrayList<>();
		Object[] values = {};
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectHome, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private String selectAll = "SELECT * FROM NEWS";

	public List<News> selectAll() {
		List<News> list = new ArrayList<>();
		Object[] values = {};
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectAll, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

//	Truy vấn tất cả bản tin cùng loại
	private String selectCategory = "SELECT * FROM NEWS WHERE CategoryId=? and id!=?";

	public List<News> selectCategory(String categoryid, String id) {
		List<News> list = new ArrayList<>();
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectCategory, categoryid, id);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

//  Truy vấn bản tin theo khóa chính
	private String selectId = "SELECT * FROM NEWS WHERE ID=?";

	public News selectId(String values) {
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectId, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				return n;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}

// Thêm mới bản tin ( tham số )
	public void insert(News news) {
		String sql = "INSERT INTO News (id,Author,title,categoryId, Image, content, postedDate,ViewCount,Home) values(?,?,?,?,?,?,?,0,1)";
		try {
			Jdbc.executeUpdate(sql, news.getId(), news.getAuthor(), news.getTitle(), news.getCategoryId(),
					news.getImage(), news.getContent(), news.getPostedDate());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

// Cập nhật bản tin theo khóa chính ( tham số )
	private String updateNewsID = "UPDATE NEWS SET TITLE=?,CONTENT=?,IMAGE=?,PostedDate =?,Author =?,CategoryId =? WHERE ID=?";

	public void updateNewsID(News news) {
		try {
			Jdbc.executeUpdate(updateNewsID, news.getTitle(), news.getContent(), news.getImage(), news.getPostedDate(),
					news.getAuthor(), news.getCategoryId(), news.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

// Xóa bản tin theo khóa chính( tham số )
	private String deleteNewsID = "DELETE FROM NEWS WHERE Id=?";

	public void deleteNewsID(String id) {
		try {
			Jdbc.executeUpdate(deleteNewsID, id);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

// Cập nhật viewcount lên 1
	private String updateViewcountID = "UPDATE NEWS SET ViewCount =1 WHERE ID=? ";

	public Object[] updateViewcountID(Object... values) {
		try {
			Jdbc.executeUpdate(updateViewcountID, values);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return values;
	}

// Truy vấn 3 bản tin có lượng view ( viewcount ) cao nhất
	private String selectTop3View = "SELECT TOP 3 * FROM News ORDER BY Viewcount DESC";

	public List<News> selectTop3View() {
		List<News> list = new ArrayList<>();
		Object[] values = {};
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectTop3View, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

//  Truy vấn 3 bản tin được Post mới nhất
	private String selectTop3Post = "SELECT TOP 3 * FROM News ORDER BY PostedDate DESC";

	public List<News> selectTop3Post() {
		List<News> list = new ArrayList<>();
		Object[] values = {};
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectTop3Post, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

// Truy vấn các bản tin của phóng viên theo id User ( tham số )
	private String selectNewsAuthor = "SELECT * FROM NEWS WHERE AUTHOR=?";

	public List<News> selectNewsAuthor(String values) {
		List<News> list = new ArrayList<>();
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectNewsAuthor, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private String selectByCategoryId = "SELECT * FROM News WHERE CategoryId = ?";

	public List<News> selectByCategoryId(String values) {
		List<News> list = new ArrayList<>();
		try {
			ResultSet resultSet = Jdbc.executeQuery(selectByCategoryId, values);
			while (resultSet.next()) {
				News n = new News();
				n.setId(resultSet.getString("id"));
				n.setTitle(resultSet.getString("title"));
				n.setImage(resultSet.getString("Image"));
				n.setContent(resultSet.getString("content"));
				n.setAuthor(resultSet.getString("Author"));
				n.setPostedDate(resultSet.getDate("postedDate"));
				n.setViewCount(resultSet.getInt("viewCount"));
				n.setHome(resultSet.getBoolean("home"));
				n.setCategoryId(resultSet.getString("categoryId"));
				list.add(n);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}