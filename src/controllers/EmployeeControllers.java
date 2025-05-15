package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Vector;

import javax.swing.JOptionPane;

import models.Employee;
import models.EmployeeManager;
import views.EmployeeUI;

public class EmployeeControllers {
	private EmployeeManager employeeManager; // Kết nối models
	private EmployeeUI employeeUI; // View

	public EmployeeControllers() {
		employeeManager = new EmployeeManager();
		employeeUI = new EmployeeUI();

		// Lấy dữ liệu từ database và hiển thị lên giao diện
		Vector<Vector<Object>> vData = employeeManager.convertVector();
		employeeUI.setDataModelTable(vData);

		// Gắn sự kiện cho nút Add (Thêm)
		employeeUI.getBtAdd().addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				try {
					String ID = employeeUI.getTextID().getText().trim();
					String name = employeeUI.getTextName().getText().trim();
					String address = employeeUI.getTextAddress().getText().trim();
					SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
					String birth = dateformat.format(employeeUI.getTextbirth().getDate());
					String phone = employeeUI.getTextPhone().getText().trim();
					String gender = employeeUI.getRdbSex2().isSelected() ? "Nữ" : "Nam";

					// Kiểm tra các trường có rỗng hay không
					if (name.isEmpty() || address.isEmpty() || birth.isEmpty() || phone.isEmpty()) {
						JOptionPane.showMessageDialog(employeeUI, "Please fill in all fields.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					// Kiểm tra và chuyển đổi dữ liệu đầu vào
					int Id = Integer.parseInt(ID);

					// Tạo đối tượng Employee
					Employee employee = new Employee(Id, name, birth, gender, 0, name, phone, " ", 0.0f, address, phone,
							"");

					// Thêm vào database
					employeeManager.create(employee);

					// Cập nhật lại bảng dữ liệu
					employeeUI.setDataModelTable(employeeManager.convertVector());
					JOptionPane.showMessageDialog(employeeUI, "Employee added successfully.", "Success",
							JOptionPane.INFORMATION_MESSAGE);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(employeeUI, "Invalid age format: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(employeeUI, "Error adding employee: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		// Gắn sự kiện cho nút Xóa
		employeeUI.getBttDelete().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					// Lấy ID nhân viên cần xóa từ bảng
					int row = employeeUI.getTable().getSelectedRow(); // Lấy dòng đã chọn
					if (row != -1) {
						// Lấy giá trị ID từ cột chứa ID (giả sử cột 0 là ID)
						Object idObj = employeeUI.getTable().getValueAt(row, 0); // Cột 0 chứa ID

						// Kiểm tra nếu ID có phải là một số hợp lệ
						if (idObj != null && idObj.toString().matches("\\d+")) {
							int id = Integer.parseInt(idObj.toString()); // Chuyển ID từ chuỗi sang số nguyên

							// Xóa nhân viên bằng cách gọi phương thức delete trong EmployeeManager
							boolean success = employeeManager.delete(id);

							// Kiểm tra xem việc xóa có thành công không
							if (success) {
								// Cập nhật lại bảng dữ liệu sau khi xóa
								Vector<Vector<Object>> updatedData = employeeManager.convertVector(); // Lấy lại dữ liệu
								employeeUI.setDataModelTable(updatedData); // Cập nhật bảng với dữ liệu mới
								JOptionPane.showMessageDialog(employeeUI, "Employee deleted successfully.", "Success",
										JOptionPane.INFORMATION_MESSAGE);
							} else {
								JOptionPane.showMessageDialog(employeeUI, "Employee not found or could not be deleted.",
										"Error", JOptionPane.ERROR_MESSAGE);
							}
						} else {
							JOptionPane.showMessageDialog(employeeUI,
									"Invalid ID format. Please select a valid employee.", "Error",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(employeeUI, "Please select a row to delete.", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(employeeUI, "Error deleting employee: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		// găbs sự kiện cho nutrs sửa
		// Gắn sự kiện cho nút Sửa
		employeeUI.getBtFix().addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					// Lấy dòng được chọn trên bảng
					int row = employeeUI.getTable().getSelectedRow();
					if (row != -1) {
						// Lấy giá trị ID từ cột đầu tiên của dòng được chọn
						Object idObj = employeeUI.getTable().getValueAt(row, 0);
						if (idObj != null && idObj.toString().matches("\\d+")) {
							int id = Integer.parseInt(idObj.toString());

							// Lấy thông tin sửa đổi từ giao diện
							String name = employeeUI.getTextName().getText().trim();
							String address = employeeUI.getTextAddress().getText().trim();
							SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
							String birth = dateformat.format(employeeUI.getTextbirth().getDate());
							String phone = employeeUI.getTextPhone().getText().trim();
							String gender = employeeUI.getRdbSex2().isSelected() ? "Nữ" : "Nam";

							// Kiểm tra các trường có rỗng không
							if (name.isEmpty() || address.isEmpty() || birth.isEmpty() || phone.isEmpty()) {
								JOptionPane.showMessageDialog(employeeUI, "Please fill in all fields.", "Error",
										JOptionPane.ERROR_MESSAGE);
								return;
							}

							// Tạo đối tượng Employee mới với thông tin đã sửa
							Employee updatedEmployee = new Employee(id, name, birth, gender, 0, name, phone, " ", 0.0f,
									address, phone, "");

							// Gọi phương thức update trong EmployeeManager
							employeeManager.update(id, updatedEmployee);

							// Cập nhật lại bảng dữ liệu
							Vector<Vector<Object>> updatedData = employeeManager.convertVector();
							employeeUI.setDataModelTable(updatedData);

							JOptionPane.showMessageDialog(employeeUI, "Employee updated successfully.", "Success",
									JOptionPane.INFORMATION_MESSAGE);
						} else {
							JOptionPane.showMessageDialog(employeeUI,
									"Invalid ID format. Please select a valid employee.", "Error",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(employeeUI, "Please select a row to edit.", "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(employeeUI, "Invalid age format: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(employeeUI, "Error updating employee: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		// Gắn sự kiện cho nút Tìm kiếm
		employeeUI.getBtSearch().addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				try {
					// Lấy giá trị nhập vào từ trường tìm kiếm
					String searchKey = employeeUI.getTextName().getText().trim();

					// Kiểm tra trường tìm kiếm có rỗng không
					if (searchKey.isEmpty()) {
						JOptionPane.showMessageDialog(employeeUI, "Please enter a name to search.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					// Tìm kiếm nhân viên bằng tên
					ArrayList<Employee> searchResults = employeeManager.searchByName(searchKey);

					// Chuyển đổi kết quả tìm kiếm sang Vector để hiển thị trên bảng
					Vector<Vector<Object>> vData = new Vector<>();
					for (Employee emp : searchResults) {
						vData.add(emp.convertVector());
					}

					// Cập nhật bảng dữ liệu với kết quả tìm kiếm
					employeeUI.setDataModelTable(vData);

					if (vData.isEmpty()) {
						JOptionPane.showMessageDialog(employeeUI, "No employees found with the given name.",
								"Search Result", JOptionPane.INFORMATION_MESSAGE);
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(employeeUI, "Error searching for employees: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		// Xử lý sự kiện khi chọn một dòng trong bảng (để hiển thị dữ liệu lên giao
		// diện)
		employeeUI.getTable().getSelectionModel().addListSelectionListener(event -> {
			int selectedRow = employeeUI.getTable().getSelectedRow();
			if (selectedRow != -1) {
				// Hiển thị thông tin dòng được chọn lên các trường nhập liệu
				employeeUI.getTextName().setText(employeeUI.getTable().getValueAt(selectedRow, 1).toString());
				String birth = employeeUI.getTable().getValueAt(selectedRow, 2).toString();
				SimpleDateFormat spdf = new SimpleDateFormat("yyyy-MM-dd");
				try {
					Date birthDate = spdf.parse(birth);
					employeeUI.getTextbirth().setDate(birthDate);
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					e1.getMessage();
				}
				employeeUI.getTextAddress().setText(employeeUI.getTable().getValueAt(selectedRow, 3).toString());
				employeeUI.getTextPhone().setText(employeeUI.getTable().getValueAt(selectedRow, 4).toString());

				// Xử lý giới tính
				String gender = employeeUI.getTable().getValueAt(selectedRow, 5).toString();
				if (gender.equalsIgnoreCase("Nam")) {
					employeeUI.getRdbSex1().setSelected(true);
				} else {
					employeeUI.getRdbSex2().setSelected(true);
				}
				employeeUI.getTextID().setText(employeeUI.getTable().getValueAt(selectedRow, 0).toString());
			}
		});

	}

	// Phương thức trả về giao diện
	public EmployeeUI getEmployeeUI() {
		return employeeUI;
	}

	public static int calculateAge(String date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		try {
			LocalDate birthDate = LocalDate.parse(date, formatter);
			LocalDate currentDate = LocalDate.now();
			return Period.between(birthDate, currentDate).getYears();
		} catch (DateTimeParseException e) {
			e.getMessage();
			return -1; // Indicating an error
		}
	}
}
