package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

import services.ConnectSQL;

public class Supplier_Manager {
	private ArrayList<Supplier> suppliers;

	public Supplier_Manager() {
		this.suppliers = this.GetAll();

	}

	public ArrayList<Supplier> GetAll() {
		ArrayList<Supplier> suppliers = new ArrayList<>();
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT * FROM supplier";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ResultSet rs = ptsm.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("supplier_id");
				String name = rs.getString("supplier_name");
				String item_name = rs.getString("supplier_item_name");

				Supplier supplier = new Supplier(id, name, item_name);
				suppliers.add(supplier);
			}

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return suppliers;
	}

	public void create_supplier(Supplier s) {

		try {
			Connection conn = ConnectSQL.getConnected();

			// lệnh insert supplier
			String query = "INSERT INTO supplier (supplier_id, supplier_name, supplier_item_name) VALUES ( ?, ?, ?)";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setInt(1, s.getSupplier_id());
			ptsm.setString(2, s.getSupplier_name());
			ptsm.setString(3, s.getSupplier_item_name());

			// update product mới
			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println("Thêm thành công " + s);
				suppliers.add(s);
			} else {
				System.out.println("Thêm lỗi");
			}

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public void update_supplier(int id, Supplier s) {
		try {
			Connection conn = ConnectSQL.getConnected();

			// viết lệnh update product
			String query = "UPDATE supplier SET supplier_name = ?, supplier_item_name = ? WHERE supplier_id=?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setString(1, s.getSupplier_name());
			ptsm.setString(2, s.getSupplier_item_name());
			ptsm.setInt(3, id);

			// update row
			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println("Sửa thành công " + s);
			} else {
				System.out.println("Sửa bị lỗi");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}

	}

	public void delete_supplier(int supplier_id_delete) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "DELETE FROM supplier WHERE supplier_id=?";
			PreparedStatement ptsm = conn.prepareStatement(query);
			ptsm.setInt(1, supplier_id_delete);

			int row = ptsm.executeUpdate();
			if (row > 0) {
				System.out.println("Xoá thành công ");
			} else {
				System.out.println("Xoá bị lỗi");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	public void display() {
		this.suppliers = GetAll();
		for (Supplier s : suppliers) {
			System.out.println(s.toString());
		}
	}

	public Vector convertToVector() {
		this.suppliers = GetAll();
		Vector Data = new Vector<>();
		for (Supplier p : suppliers)
			Data.add(p.ConvertVector());
		return Data;
	}

	public Vector convertToVector(ArrayList<Supplier> Supplier) {
		Vector Data = new Vector<>();
		for (Supplier s : Supplier)
			Data.add(s.ConvertVector());
		return Data;
	}

}
