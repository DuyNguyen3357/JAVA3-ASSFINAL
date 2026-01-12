
package DAO;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Entity.User; // Import entity User của bạn
import Utils.Jdbc; // Import helper Jdbc của bạn

public class UserDao {

	public void insert(User user) {
		String sql = "INSERT INTO Users (id, fullname, password, birthday, gender, mobile, email, role) "
				+ " VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try {
			Jdbc.executeUpdate(sql, user.getId(), user.getFullname(), user.getPassword(), user.getBirthday(),
					user.isGender(), user.getMobile(), user.getEmail(), user.isRole());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void update(User user) {
		String sql = "UPDATE Users SET fullname = ?, password = ?, birthday = ?, gender = ?, "
				+ " mobile = ?, email = ?, role = ? WHERE id = ?";
		try {
			Jdbc.executeUpdate(sql, user.getFullname(), user.getPassword(), user.getBirthday(), user.isGender(),
					user.getMobile(), user.getEmail(), user.isRole(), user.getId());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void delete(String id) {
		String sql = "DELETE FROM Users WHERE id = ?";
		try {
			Jdbc.executeUpdate(sql, id);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<User> selectAll() {
		String sql = "SELECT * FROM Users";
		List<User> list = new ArrayList<>();
		try {
			ResultSet rs = Jdbc.executeQuery(sql);
			while (rs.next()) {
				list.add(readFromResultSet(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public User selectById(String id) {
		String sql = "SELECT * FROM Users WHERE id = ?";
		try {
			ResultSet rs = Jdbc.executeQuery(sql, id);
			if (rs.next()) {
				return readFromResultSet(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public User checkLogin(String id, String password) {
		String sql = "SELECT * FROM Users WHERE id = ? AND password = ?";
		try {
			ResultSet rs = Jdbc.executeQuery(sql, id, password);
			if (rs.next()) {
				return readFromResultSet(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * Hàm helper để đọc dữ liệu từ ResultSet (tránh lặp code)
	 */
	private User readFromResultSet(ResultSet rs) throws Exception {
		return User.builder().id(rs.getString("id")).fullname(rs.getString("fullname"))
				.password(rs.getString("password")).birthday(rs.getDate("birthday")).gender(rs.getBoolean("gender"))
				.mobile(rs.getString("mobile")).email(rs.getString("email")).role(rs.getBoolean("role")).build();

	}
}
