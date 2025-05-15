package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

import services.ConnectSQL;

public class EmployeeManager {
	private ArrayList<Employee> employees;

	// Constructor
	public EmployeeManager() {
		this.employees = getAll();
	}

	// Lấy danh sách tất cả nhân viên từ database
	public ArrayList<Employee> getAll() {
		ArrayList<Employee> employees = new ArrayList<>();
		String query = "SELECT * FROM userinfo";

		try (Connection conn = ConnectSQL.getConnected();
				PreparedStatement ptsm = conn.prepareStatement(query);
				ResultSet rs = ptsm.executeQuery()) {

			while (rs.next()) {
				int id = rs.getInt("user_id");
				String name = rs.getString("lastname");
				String birth = rs.getString("birth");
				String gender = rs.getString("gender");
				int role_id = rs.getInt("role_id");
				String username = rs.getString("username");
				String password = rs.getString("password");
				float salary = rs.getFloat("salary");
				String address = rs.getString("address");
				String phoneNumber = rs.getString("phoneNumber");
				String email = rs.getString("email");

				Employee employee = new Employee(id, name, birth, gender, role_id, username, password, "", salary,
						address, phoneNumber, email);
				employees.add(employee);
			}
		} catch (SQLException e) {
			System.err.println("Error in getAll: " + e.getMessage());
		}
		return employees;
	}

	// Thêm nhân viên mới
	public void create(Employee p) {
		String query = "INSERT INTO userinfo (user_id, lastname, birth, gender, address, phoneNumber, salary, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = ConnectSQL.getConnected(); PreparedStatement ptsm = conn.prepareStatement(query)) {

			ptsm.setInt(1, p.getUserId());
			ptsm.setString(2, p.getName());
			ptsm.setString(4, p.getGender());
			ptsm.setString(5, p.getAddress());
			ptsm.setString(6, p.getPhone());
			ptsm.setFloat(7, p.getSalary());
			ptsm.setString(8, p.getEmail());

			int row = ptsm.executeUpdate();

			if (row > 0) {
				System.out.println("Employee added successfully: " + p);
				this.employees.add(p); // Cập nhật danh sách local
			} else {
				System.err.println("Failed to add employee.");
			}
		} catch (SQLException e) {
			System.err.println("Error in create: " + e.getMessage());
		}
	}

	// Cập nhật nhân viên
	public void update(int id, Employee p) {
		String query = "UPDATE userinfo SET lastname=?, birth=?, gender=?, salary=?, address=?, phoneNumber=?, email = ? WHERE user_id=?";

		try (Connection conn = ConnectSQL.getConnected(); PreparedStatement ptsm = conn.prepareStatement(query)) {

			ptsm.setString(1, p.getName());
			ptsm.setString(2, p.getBirth());
			ptsm.setString(3, p.getGender());
			ptsm.setFloat(4, p.getSalary());
			ptsm.setString(5, p.getAddress());
			ptsm.setString(6, p.getPhone());
			ptsm.setString(7, p.getEmail());
			ptsm.setInt(8, id);

			int row = ptsm.executeUpdate();

			if (row > 0) {
				System.out.println("Employee updated successfully.");
				// Cập nhật danh sách local
				for (int i = 0; i < employees.size(); i++) {
					if (employees.get(i).getUserId() == id) {
						employees.set(i, p);
						break;
					}
				}
			} else {
				System.err.println("Failed to update employee.");
			}
		} catch (SQLException e) {
			System.err.println("Error in update: " + e.getMessage());
		}
	}

	// Xóa nhân viên
	public boolean delete(int id) {
		String query = "DELETE FROM userinfo WHERE user_id=?";

		try (Connection conn = ConnectSQL.getConnected(); PreparedStatement ptsm = conn.prepareStatement(query)) {

			ptsm.setInt(1, id);

			int row = ptsm.executeUpdate();

			if (row > 0) {
				System.out.println("Employee deleted successfully.");
				employees.removeIf(emp -> emp.getUserId() == id); // Xóa khỏi danh sách local
				return true;
			} else {
				System.err.println("Failed to delete employee.");
			}
		} catch (SQLException e) {
			System.err.println("Error in delete: " + e.getMessage());
		}
		return false;
	}

	// Tìm kiếm nhân viên theo tên
	public ArrayList<Employee> searchByName(String name) {
		ArrayList<Employee> result = new ArrayList<>();
		for (Employee emp : employees) {
			if (emp.getName().toLowerCase().contains(name.toLowerCase())) {
				result.add(emp);
			}
		}
		return result;
	}

	// Chuyển đổi danh sách nhân viên thành Vector để hiển thị trên giao diện
	public Vector<Vector<Object>> convertVector() {
		Vector<Vector<Object>> v = new Vector<>();
		for (Employee p : employees) {
			v.add(p.convertVector());
		}
		return v;
	}
}
