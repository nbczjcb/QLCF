package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import services.ConnectSQL;

public abstract class Users {
	private int userId;
	private String name;
	private String birth;
	private String gender;
	private int role_id;
	private String username;
	private String password;

	public Users() {
		this.userId = 0;
		this.name = "";
		this.birth = "";
		this.gender = "";
		this.role_id = 0;
		this.username = "";
		this.password = "";

	}

	public Users(int userId, String name, String birth, String gender, int role_id, String username, String password) {
		this.userId = userId;
		this.name = name;
		this.birth = birth;
		this.gender = gender;
		this.role_id = role_id;
		this.username = username;
		this.password = password;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBirth() {
		return birth;
	}

	public void setBirth(String birth) {
		this.birth = birth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getRole_id() {
		return role_id;
	}

	public void setRole_id(int role_id) {
		this.role_id = role_id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean checkLogin(String usernameField, String passwordDField) {

		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT * FROM userinfo";
			PreparedStatement ptsm;
			ptsm = conn.prepareStatement(query);

			ResultSet rs = ptsm.executeQuery();
			while (rs.next()) {

				String username = rs.getString("username");
				String password = rs.getString("password");
				int roleid = rs.getInt("role_id");

				if (usernameField.equals(username) && passwordDField.equals(password)) {
					return true;
				}
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;

	}

	public abstract String toString();

	public int checkRole(String usernameField) {
		int roleId = -1; // Mặc định -1 để biểu thị không tìm thấy
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT role_id FROM userinfo WHERE username = ?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setString(1, usernameField); // Gắn giá trị usernameField vào truy vấn

			ResultSet rs = ptsm.executeQuery();
			if (rs.next()) {
				roleId = rs.getInt("role_id"); // Lấy role_id từ kết quả
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return roleId; // Trả về role_id (hoặc -1 nếu không tìm thấy)
	}

	public int checkID(String usernameField) {
		int userID = 0; // Mặc định -1 để biểu thị không tìm thấy
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT user_id FROM userinfo WHERE username = ?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setString(1, usernameField); // Gắn giá trị usernameField vào truy vấn

			ResultSet rs = ptsm.executeQuery();
			if (rs.next()) {
				userID = rs.getInt("user_id"); // Lấy role_id từ kết quả
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return userID; // Trả về role_id (hoặc -1 nếu không tìm thấy)
	}

}