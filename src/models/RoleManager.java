package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

//import com.mysql.cj.xdevapi.PreparableStatement;

import services.ConnectMySQL;

public class RoleManager {
	private ArrayList<Role> roles;

	public RoleManager() {
		this.roles = this.getAll();
	}

	// lấy dữ liệu từ bảng quyền
	public ArrayList<Role> getAll() {
		ArrayList<Role> roles = new ArrayList<>();

		try {
			Connection conn = ConnectMySQL.getConnected();

			String query = "SELECT * FROM userinfo";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ResultSet rs = ptsm.executeQuery(); // thuc thi cau lenh va tra ve kewt qua

			// đọc từng dòng và lấy dữ liệu của từng dòng trong bảng
			while (rs.next()) {

				String name = rs.getString("name");

				Role role = new Role(name);
				roles.add(role);

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		return roles;
	}

	// thêm dữ liệu vào bảng nhân viên
	public void create(Role p) {

		try {
			Connection conn = ConnectMySQL.getConnected();

			String query = "INSERT INTO role ( name) VALUES (?);";
			PreparedStatement ptsm = conn.prepareStatement(query);

			ptsm.setString(0, p.getName());
			int row = ptsm.executeUpdate(); // thưc thi câu lệnh và trả về số dòng đã thay đổi

			// kiem tra so hàng

			if (row > 0) {
				System.out.println(" Update Suscessfull" + p);
				roles.add(p);
			} else {
				System.out.println(" Add Error ");
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}

	// sửa dữ liệu
	public void update(int id, Role p) {

		try {
			Connection conn = ConnectMySQL.getConnected();
			String query = "UPDATE role SET  name=? ";
			PreparedStatement ptsm = conn.prepareStatement(query);

			ptsm.setString(0, p.getName());
			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println(" fix suscessfull" + p);
				roles.add(p);
			} else {
				System.out.println(" Add Error ");
			}
		} catch (SQLException e) {
			System.out.println(e.getErrorCode());
		}
	}

	// xóa dữ liệu
	public void delete(int id) {
		Connection conn = ConnectMySQL.getConnected();
		String query = "DELETE FROM userinfo WHERE user_id=?";
		try {
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setInt(1, id);
			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println(" Delete Suscessfull");

			} else {
				System.out.println(" Delete Error ");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getErrorCode());
		}

	}

	// hien thi danh sach nhan vien
	public void display() {
		this.roles = getAll();
		for (Role p : roles) {
			System.out.println(p);
		}
	}

}
