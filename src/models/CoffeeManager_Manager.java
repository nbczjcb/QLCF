package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import services.ConnectSQL;

public class CoffeeManager_Manager {
	public static ArrayList<CoffeeManager> getAll() {
		// đọc dữ liệu coffeeManager từ database
		ArrayList<CoffeeManager> cfms = new ArrayList<CoffeeManager>();

		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT * FROM userinfo";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ResultSet rs = ptsm.executeQuery();
//			
			while (rs.next()) {
				int user_id = rs.getInt("user_id");
				String firstname = rs.getString("firstname");
				String lastname = rs.getString("lastname");
				String birth = rs.getString("birth");
				String gender = rs.getString("gender");
				String username = rs.getString("username");
				String password = rs.getString("password");
				float salary = rs.getFloat("salary");
				int role_id = rs.getInt("role_id");

				CoffeeManager cf = new CoffeeManager(user_id, lastname, birth, gender, role_id, username, password,
						salary);
				cfms.add(cf);

			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.getErrorCode();
		}

		return cfms;

	}

	public static void Create(CoffeeManager cfm) {

		// thêm dữ liệu
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "INSERT INTO userinfo (lastname , birth , gender, role_id, username, password,salary) VALUES (?,?,?,NULL,?,?,?)";
			PreparedStatement ptsm = conn.prepareStatement(query);

			ptsm.setString(1, cfm.getName());
			ptsm.setString(2, cfm.getBirth());
			ptsm.setString(3, cfm.getGender());
			ptsm.setString(4, cfm.getUsername());
			ptsm.setString(5, cfm.getPassword());
			ptsm.setDouble(6, cfm.getSalary());

			int rows = ptsm.executeUpdate();
			if (rows > 0)
				System.out.println("Thêm thành công");
			else
				System.out.println("Thêm thất bại");

			System.out.println(rows);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.getErrorCode();
		}
	}

	public static void delete(int id) {

		// xóa dữ liệu

		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "DELETE FROM userinfo WHERE user_id = ?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setInt(1, id);

			int rows = ptsm.executeUpdate();
			if (rows > 0)
				System.out.println("Xóa thành công");
			else
				System.out.println("Xóa thất bại");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.getErrorCode();
		}

	}

	public static void update(int id, CoffeeManager cfm) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "UPDATE userinfo SET lastname=? , birth=? , gender=?, username=?, password=?  , salary=?  WHERE user_id = ?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setString(1, cfm.getName());
			ptsm.setString(2, cfm.getBirth());
			ptsm.setString(3, cfm.getGender());
			ptsm.setString(4, cfm.getName());
			ptsm.setString(5, cfm.getPassword());
			ptsm.setDouble(6, cfm.getSalary());
			ptsm.setInt(7, id);

			int rows = ptsm.executeUpdate();
			if (rows > 0)
				System.out.println("Sửa thành công");
			else
				System.out.println("Sửa  thất bại");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.getErrorCode();
		}
	}
}
