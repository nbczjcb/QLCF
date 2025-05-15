package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.JOptionPane;

import services.ConnectSQL;

public class Product_Manager {

	private ArrayList<Product> Products;

	public Product_Manager() {
		this.Products = this.GetAll();

	}

	public ArrayList<Product> GetAll() {
		ArrayList<Product> products = new ArrayList<Product>();
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "SELECT prd.product_id as id, prd.product_name as name, prd.product_price as price, "
					+ "COALESCE(prd.product_type_id, 0) as type_id, "
					+ "COALESCE(prdt.product_type_name, 'Unknown') as type_name " + "FROM product AS prd "
					+ "LEFT JOIN producttype AS prdt ON prd.product_type_id = prdt.product_type_id";
			PreparedStatement getStmt = conn.prepareStatement(query);
			ResultSet rs = getStmt.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				Float price = rs.getFloat("price");
				int type_id = rs.getInt("type_id");
				String type_name = rs.getString("type_name");

				Product product = new Product(id, name, price, type_id, type_name);
				products.add(product);
			}

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return products;
	}

	public void create_product(Product p) {
		try {
			Connection conn = ConnectSQL.getConnected();

			// Kiểm tra sự tồn tại của product_id
			String queryCheckProductId = "SELECT COUNT(*) FROM product WHERE product_id = ?";
			try (PreparedStatement findStmtProduct = conn.prepareStatement(queryCheckProductId)) {
				findStmtProduct.setInt(1, p.getProduct_id());
				try (ResultSet rsProduct = findStmtProduct.executeQuery()) {
					if (rsProduct.next() && rsProduct.getInt(1) > 0) {
						JOptionPane.showMessageDialog(null, "Đã tồn tại id sản phẩm");
						return;
					}
				}
			}

			// Kiểm tra sự tồn tại của product_type_id
			String queryCheckProductType = "SELECT 1 FROM producttype WHERE product_type_id = ?";
			try (PreparedStatement findStmtType = conn.prepareStatement(queryCheckProductType)) {
				findStmtType.setInt(1, p.getProduct_type_id());
				try (ResultSet rsType = findStmtType.executeQuery()) {
					if (!rsType.next()) {
						// Thêm producttype nếu chưa tồn tại
						String queryInsertProductType = "INSERT INTO producttype (product_type_id, product_type_name) VALUES (?,?)";
						try (PreparedStatement createTypeStmt = conn.prepareStatement(queryInsertProductType)) {
							createTypeStmt.setInt(1, p.getProduct_type_id());
							createTypeStmt.setString(2, p.getProduct_type_name());
							createTypeStmt.executeUpdate();
						}
					}
				}
			}

			// Thêm product mới
			String queryInsertProduct = "INSERT INTO product (product_id, product_name, product_price, product_type_id) VALUES (?, ?, ?, ?)";
			try (PreparedStatement createProductStmt = conn.prepareStatement(queryInsertProduct)) {
				createProductStmt.setInt(1, p.getProduct_id());
				createProductStmt.setString(2, p.getProduct_name());
				createProductStmt.setFloat(3, p.getProduct_price());
				createProductStmt.setInt(4, p.getProduct_type_id());

				int row = createProductStmt.executeUpdate();
				if (row > 0) {
					JOptionPane.showMessageDialog(null, "Thêm thành công");
					Products.add(p);
				} else {
					JOptionPane.showMessageDialog(null, "Thêm lỗi");
				}
			}

		} catch (SQLException e) {
			System.out.println("Lỗi: " + e.getMessage());
		}
	}

	public void create_type(int type_id, String type_name) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String queryCheckProductType = "SELECT 1 FROM producttype WHERE product_type_id = ?";
			try (PreparedStatement findStmtType = conn.prepareStatement(queryCheckProductType)) {
				findStmtType.setInt(1, type_id);
				try (ResultSet rsType = findStmtType.executeQuery()) {
					if (!rsType.next()) {
						// Thêm producttype nếu chưa tồn tại
						String queryInsertProductType = "INSERT INTO producttype (product_type_id, product_type_name) VALUES (?, ?)";
						try (PreparedStatement createTypeStmt = conn.prepareStatement(queryInsertProductType)) {
							createTypeStmt.setInt(1, type_id);
							createTypeStmt.setString(2, type_name);
							createTypeStmt.executeUpdate();

						}
						;
					}
				}
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void update_product(int id, Product p) {
		try {
			Connection conn = ConnectSQL.getConnected();

			// kiểm tra tồn tại product_type_id
			String query2 = "SELECT 1 FROM producttype WHERE product_type_id = ?";
			PreparedStatement findStmt = conn.prepareStatement(query2);
			findStmt.setInt(1, p.getProduct_type_id());
			ResultSet rs = findStmt.executeQuery();
			if (!rs.next()) {
				System.out.println("Lỗi: Không tồn tại loại sản phẩm này");
				p.setProduct_type_id(0);
				return;
			}

			// viết lệnh update product
			String query = "UPDATE product SET product_name=?, product_price=?, product_type_id=? WHERE product_id=?;"
					+ "UPDATE producttype SET product_type_name = ? WHERE product_type_id = ?";
			PreparedStatement updateStmt = conn.prepareStatement(query);
			updateStmt.setString(1, p.getProduct_name());
			updateStmt.setFloat(2, p.getProduct_price());
			updateStmt.setInt(3, p.getProduct_type_id());
			updateStmt.setInt(4, id);
			updateStmt.setString(5, p.getProduct_type_name());
			updateStmt.setInt(6, p.getProduct_type_id());

			// update row
			int row = updateStmt.executeUpdate();
			if (row > 0) {
				System.out.println("Sửa thành công " + p);
			} else {
				System.out.println("Sửa bị lỗi");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}

	}

	public void update_type(int type_id, String type_name) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "update producttype set product_type_name =? where product_type_id = ? ";
			PreparedStatement updateStmt = conn.prepareStatement(query);
			updateStmt.setString(1, type_name);
			updateStmt.setInt(2, type_id);

			int row = updateStmt.executeUpdate();
			if (row > 0) {
				System.out.println("Sửa thành công ");
			} else {
				System.out.println("Sửa bị lỗi");
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public void delete_product(int product_id_delete) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String query = "DELETE FROM product WHERE product_id=?";
			PreparedStatement deleteStmt = conn.prepareStatement(query);
			deleteStmt.setInt(1, product_id_delete);

			int row = deleteStmt.executeUpdate();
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

	public void delete_type(int product_type_id) {
		try {
			Connection conn = ConnectSQL.getConnected();
			String updateQuery = "UPDATE product SET product_type_id = NULL WHERE product_type_id = ?";
			PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
			updateStmt.setInt(1, product_type_id);
			updateStmt.executeUpdate();

			// Xóa loại sản phẩm
			String deleteQuery = "DELETE FROM producttype WHERE product_type_id = ?";
			PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery);
			deleteStmt.setInt(1, product_type_id);
			int row = deleteStmt.executeUpdate();

			if (row > 0) {
				System.out.println("Xoá thành công ");
			} else {
				System.out.println("Xoá bị lỗi");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public ArrayList<Product> Search(String find_text) {
		ArrayList<Product> products = new ArrayList<Product>();
		Connection connection = ConnectSQL.getConnected();

		// Query search
		String query = "SELECT * FROM product AS prd INNER JOIN producttype AS prdt ON prd.product_type_id = prdt.product_type_id "
				+ "WHERE prd.product_id LIKE ? OR prd.product_name LIKE ? OR prd.product_price LIKE ? OR "
				+ "prdt.product_type_id LIKE ? OR prdt.product_type_name LIKE ?";

		try (PreparedStatement searchStmt = connection.prepareStatement(query)) {
			find_text = "%" + find_text + "%";
			searchStmt.setString(1, find_text);
			searchStmt.setString(2, find_text);
			searchStmt.setString(3, find_text);
			searchStmt.setString(4, find_text);
			searchStmt.setString(5, find_text);

			try (ResultSet rs = searchStmt.executeQuery()) {
				while (rs.next()) {
					int productId = rs.getInt("product_id");
					String productName = rs.getString("product_name");
					float productPrice = rs.getFloat("product_price");
					int productTypeId = rs.getInt("product_type_id");
					String productTypeName = rs.getString("product_type_name");

					// Tạo đối tượng Product và thêm vào danh sách
					Product product = new Product(productId, productName, productPrice, productTypeId, productTypeName);
					products.add(product);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return products;
	}

	public void display() {
		this.Products = GetAll();
		for (Product p : Products) {
			System.out.println(p.toString());
		}
	}

	public Vector convertToVector() {
		this.Products = GetAll();
		Vector Data = new Vector<>();
		for (Product p : Products)
			Data.add(p.ConvertVector());
		return Data;
	}

	public Vector convertToVector(ArrayList<Product> Products) {
		Vector Data = new Vector<>();
		for (Product p : Products)
			Data.add(p.ConvertVector());
		return Data;
	}

}