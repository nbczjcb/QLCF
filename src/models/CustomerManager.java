package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import services.ConnectSQL;

public class CustomerManager {
	private ArrayList<Customer> customers;

	public CustomerManager() {
		this.customers = this.getAll();

	}

	// Lấy dữ liệu từ khách hàng
	public ArrayList<Customer> getAll() {
		ArrayList<Customer> customers = new ArrayList<>();
		try {
			Connection conn = ConnectSQL.getConnected();

			String query = "SELECT * FROM userinfo";
			PreparedStatement ptsm = conn.prepareStatement(query);
			// thực thi câu lệnh và trả về kết quả
			ResultSet rs = ptsm.executeQuery();

			// đọc từng dòng và lấy dữ liệu trong bảng
			while (rs.next()) {
				int id = rs.getInt("user_id");
				String name = rs.getString("lastname");
				String birth = rs.getString("birth");
				String gender = rs.getString("gender");
				int role_id = rs.getInt("role_id");
				String username = rs.getString("username");
				String password = rs.getString("password");
				String address = rs.getString("address");
				String phoneNumber = rs.getString("phoneNumber");
				String email = rs.getString("email");

				Customer customer = new Customer(id, name, birth, gender, role_id, username, password, " ", phoneNumber,
						email);
				customers.add(customer);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getErrorCode());
		}
		return customers;

	}

	// Thêm dữ liệu từ bảng khách hàng
	public ArrayList<Customer> create(Customer c) {

		try {
			Connection conn = ConnectSQL.getConnected();
			ArrayList<Customer> customers = new ArrayList<Customer>();
			String query = "INSERT INTO userinfo ( lastname, birth, gender, address, phoneNumber, email) VALUES ( ?, ?, ?, ?, ?, ?);";
			PreparedStatement ptsm = conn.prepareStatement(query);

			ptsm.setString(1, c.getName());
			ptsm.setString(2, c.getBirth());
			ptsm.setString(3, c.getGender());
			ptsm.setString(4, c.getAddress());
			ptsm.setString(5, c.getPhoneNumner());
			ptsm.setString(6, c.getEmail());
			ptsm.executeUpdate();

			int row = ptsm.executeUpdate(); // thưc thi câu lệnh và trả về số dòng đã thay đổi

			// kiem tra so hàng

			if (row > 0) {
				System.out.println(" Update Suscessfull");
				customers.add(c);

			} else {
				System.out.println(" Add Error ");
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return customers;
	}

	// sửa dữ liệu
	public void update(int id, Customer c) {
		Connection conn = ConnectSQL.getConnected();
		String query = "UPDATE userinfo SET  lastname=?, birth=?, gender=?, address=? , phoneNumber=?, email=? WHERE user_id=? ";
		try {
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setString(1, c.getName());
			ptsm.setString(2, c.getBirth());
			ptsm.setString(3, c.getGender());
			ptsm.setString(4, c.getAddress());
			ptsm.setString(5, c.getPhoneNumner());
			ptsm.setString(6, c.getEmail());
			ptsm.setInt(7, id);

			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println(" fix suscessfull");
				customers.add(c);
			} else {
				System.out.println(" Add Error ");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getErrorCode());
		}

	}

	// xóa dữ liệu

	public void delete(int id) {
		Connection conn = ConnectSQL.getConnected();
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

	// hiênr thị danh sách khách hàng
	public void display() {
		this.customers = getAll();

		for (Customer c : customers) {
			System.out.println(c);
		}
	}

}
