package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

//import models.ImageProduct_Manager;
import models.Product;
import models.Product_Manager;
import views.ProductUI;

public class ProductControllers {

	private ProductUI productUI;
	private Product_Manager product_Manager;

	public ProductControllers() {

		productUI = new ProductUI();
		product_Manager = new Product_Manager();
		this.slove_ActionListener();
		this.loadData();
		this.solveMouseListener();

	}

	public ProductControllers(ProductUI productUI, Product_Manager product_Manager) {
		this.productUI = productUI;
		this.product_Manager = product_Manager;
		this.slove_ActionListener();
		this.loadData();
		this.solveMouseListener();

	}

	// phương thức tải dữ liệu
	public void loadData() {
		Vector data_table = product_Manager.convertToVector();
		productUI.setDataModelTable(data_table);
	}

	public void slove_ActionListener() {

		// thêm sản phẩm
		productUI.getBtnAdd().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// lấy dữ liệu từ panel info
				int id_product = Integer.parseInt(productUI.getTF_id().getText());
				String name_product = productUI.getTF_name().getText();
				float price = Float.parseFloat(productUI.getTF_price().getText());
				int id_type_product = Integer.parseInt(productUI.getTF_id_type().getText());
				String name_type_product = productUI.getTF_name_type().getText();

				System.out.println(id_product + ", " + name_product + ", " + price + ", " + id_type_product + ", "
						+ name_type_product);

				// tạo sản phẩm mới
				Product p = new Product(id_product, name_product, price, id_type_product, name_type_product);
				product_Manager.create_product(p);
				// cập nhật bảng, thông báo
				loadData();
				productUI.clearData();

			}
		});

		// cập nhật sản phẩm
		productUI.getBtnUpdate().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// tìm đối tượng cần sửa
				int row = productUI.getTable().getSelectedRow();
				if (row == -1) {
//					JOptionPane.showMessageDialog(null, "Cần chọn dòng cần sửa trong bảng");
					return;
				}
				DefaultTableModel model = (DefaultTableModel) productUI.getTable().getModel();
				int oldId_product = (int) model.getValueAt(row, 0);
				String name_product = productUI.getTF_name().getText();
				float price_product = Float.parseFloat(productUI.getTF_price().getText());
				int id_type_product = Integer.parseInt(productUI.getTF_id_type().getText());
				String name_type_product = productUI.getTF_name_type().getText();

				// thực hiện sửa sản phẩm
				Product product_update = new Product(0, name_product, price_product, id_type_product,
						name_type_product);
				product_Manager.update_product(oldId_product, product_update);
				// cập nhật bảng, thông báo
				loadData();
				productUI.clearData();
				JOptionPane.showMessageDialog(null, "Sửa thành công");

			}
		});

		// xóa sản phẩm
		productUI.getBtnDelete().addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				// tìm đối tượng cần xóa trong bảng
				int row = productUI.getTable().getSelectedRow();
				if (row == -1) {
					JOptionPane.showMessageDialog(null, "Cần chọn dòng cần xoá trong bảng");
					return;
				}
				DefaultTableModel model = (DefaultTableModel) productUI.getTable().getModel();
				int id = (int) model.getValueAt(row, 0);// lấy id của đối tượng

				product_Manager.delete_product(id);// thực hiện xóa đối tượng
				loadData();// cập nhật bảng
				JOptionPane.showMessageDialog(null, "Xoá thành công id: " + id);
				productUI.clearData();

			}
		});

		// thêm loại sản phẩm
		productUI.getBtnAdd_type().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// Tạo JDialog
				JDialog dialog = new JDialog((java.awt.Frame) null, "Thêm loại sản phẩm", true);
				dialog.setLayout(new java.awt.GridLayout(3, 2, 5, 5));

				// Thêm các trường nhập liệu vào JDialog
				dialog.add(new javax.swing.JLabel("Nhập ID loại sản phẩm (type_id):"));
				JTextField typeIdField = new JTextField();
				dialog.add(typeIdField);
				dialog.add(new javax.swing.JLabel("Nhập tên loại sản phẩm (type_name):"));
				JTextField typeNameField = new JTextField();
				dialog.add(typeNameField);

				// Thêm nút xác nhận và hủy
				JButton btnOk = new JButton("OK");
				JButton btnCancel = new JButton("Cancel");
				dialog.add(btnOk);
				dialog.add(btnCancel);

				// Xử lý nút OK
				btnOk.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						try {
							int typeId = Integer.parseInt(typeIdField.getText().trim());
							String typeName = typeNameField.getText().trim();

							// Gọi phương thức create_type
							product_Manager.create_type(typeId, typeName);
							JOptionPane.showMessageDialog(dialog, "Thêm loại sản phẩm thành công!", "Thông báo",
									JOptionPane.INFORMATION_MESSAGE);
							dialog.dispose();
						} catch (NumberFormatException ex) {
							JOptionPane.showMessageDialog(dialog, "ID loại sản phẩm phải là số nguyên hợp lệ!", "Lỗi",
									JOptionPane.ERROR_MESSAGE);
						}
					}
				});

				// Xử lý nút Cancel
				btnCancel.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dialog.dispose();
					}
				});

				// Hiển thị JDialog
				dialog.setSize(400, 200);
				dialog.setLocationRelativeTo(null);
				dialog.setVisible(true);
			}
		});

		productUI.getBtnUpdate_type().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Hiển thị hộp thoại để nhập type_id và type_name
				JTextField typeIdField = new JTextField();
				JTextField typeNameField = new JTextField();

				Object[] message = { "Nhập ID loại sản phẩm (type_id):", typeIdField,
						"Nhập tên loại sản phẩm (type_name):", typeNameField };

				int option = JOptionPane.showConfirmDialog(null, message, "Cập nhật loại sản phẩm",
						JOptionPane.OK_CANCEL_OPTION);
				if (option == JOptionPane.OK_OPTION) {
					try {
						int typeId = Integer.parseInt(typeIdField.getText().trim());
						String typeName = typeNameField.getText().trim();

						// Gọi phương thức update_type trong Product_Manager
						product_Manager.update_type(typeId, typeName);

						// Thông báo thành công
						JOptionPane.showMessageDialog(null, "Cập nhật loại sản phẩm thành công!", "Thông báo",
								JOptionPane.INFORMATION_MESSAGE);

						// Cập nhật lại dữ liệu trong bảng
						loadData();
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(null, "ID loại sản phẩm phải là số nguyên hợp lệ!", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});

		// Xử lý sự kiện cho nút btnDelete_type
		productUI.getBtnDelete_type().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Hiển thị hộp thoại để nhập ID loại sản phẩm muốn xóa
				String input = JOptionPane.showInputDialog(null, "Nhập ID loại sản phẩm muốn xóa:");

				if (input != null && !input.trim().isEmpty()) {
					try {
						int idTypeToDelete = Integer.parseInt(input.trim());

						// Xác nhận việc xóa loại sản phẩm
						int confirm = JOptionPane.showConfirmDialog(null,
								"Bạn có chắc chắn muốn xóa loại sản phẩm có ID: " + idTypeToDelete + "?",
								"Xác nhận xóa", JOptionPane.YES_NO_OPTION);

						// Nếu người dùng xác nhận xóa
						if (confirm == JOptionPane.YES_OPTION) {
							// Gọi phương thức delete_type trong Product_Manager
							product_Manager.delete_type(idTypeToDelete);
							JOptionPane.showMessageDialog(null,
									"Xóa thành công loại sản phẩm có ID: " + idTypeToDelete);

							// Cập nhật lại dữ liệu hiển thị
							loadData();
						}
					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(null, "ID loại sản phẩm phải là một số nguyên hợp lệ!", "Lỗi",
								JOptionPane.ERROR_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(null, "ID loại sản phẩm không được để trống!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		productUI.getBtnSearch().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("Đã bấm tìm kiếm");
				String text = JOptionPane.showInputDialog(null, "Thông tin cần tìm kiếm");
				System.out.println(text);

				ArrayList<Product> products = product_Manager.Search(text);
				Vector data = product_Manager.convertToVector(products);
				productUI.setDataModelTable(data);
			}
		});

		productUI.getBtnReset().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Vector data_table = product_Manager.convertToVector();
				productUI.setDataModelTable(data_table);
				productUI.getTF_id().setText("");
				productUI.getTF_name().setText("");
				productUI.getTF_id_type().setText("");
				productUI.getTF_name_type().setText("");
				productUI.getTF_price().setText("");
			}
		});

	}

	public void solveMouseListener() {
		productUI.getTable().addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row = productUI.getTable().getSelectedRow();

				if (row != -1) {
					DefaultTableModel model = (DefaultTableModel) productUI.getTable().getModel();
					int id_product = (int) model.getValueAt(row, 0);
					String name_product = (String) model.getValueAt(row, 1);
					float price = Float.parseFloat(model.getValueAt(row, 2).toString());
					int id_type_product = (int) model.getValueAt(row, 3);
					String name_type_product = (String) model.getValueAt(row, 4);

					// Hiển thị dữ liệu vào các trường nhập liệu
					productUI.getTF_id().setText(String.valueOf(id_product));
					productUI.getTF_name().setText(name_product);
					productUI.getTF_price().setText(String.valueOf(price));
					productUI.getTF_id_type().setText(String.valueOf(id_type_product));
					productUI.getTF_name_type().setText(name_type_product);

					// Hiển thị hình ảnh (nếu có)

				}
			}
		});

	}

	public ProductUI getProductUI() {
		return productUI;
	}

	public void setProductUI(ProductUI productUI) {
		this.productUI = productUI;
	}

	public Product_Manager getProduct_Manager() {
		return product_Manager;
	}

	public void setProduct_Manager(Product_Manager product_Manager) {
		this.product_Manager = product_Manager;
	}

	public static void main(String[] args) {
		new ProductControllers();
	}

}
