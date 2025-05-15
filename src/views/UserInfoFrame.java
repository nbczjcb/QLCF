package views;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.toedter.calendar.JDateChooser;

import models.Customer;
import models.CustomerManager;
import models.Employee;
import models.EmployeeManager;

public class UserInfoFrame extends JFrame {
	private JTextField txtName, txtBirth, txtGender, txtUsername, txtSalary, txtAddress, txtPhone, txtEmail;

	private JDateChooser dateChooser;

	private JPasswordField txtPassword;
	private JButton btnUpdate, btnExit;
	private int userId, roleID;
	private EmployeeManager employeeManager;

	public UserInfoFrame(int userId, int roleID) {
		this.userId = userId;
		this.roleID = roleID;
		this.employeeManager = new EmployeeManager();

		setTitle("Thông tin người dùng");
		setSize(400, 500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Không tắt toàn bộ app
		setLayout(new GridLayout(10, 2, 5, 5));

		// Giao diện
		add(new JLabel("Tên:"));
		txtName = new JTextField();
		add(txtName);

		add(new JLabel("Ngày sinh:"));
		dateChooser = new JDateChooser();
		dateChooser.setDateFormatString("yyyy-MM-dd"); // định dạng hiển thị
		add(dateChooser);

		add(new JLabel("Giới tính:"));
		txtGender = new JTextField();
		add(txtGender);

		add(new JLabel("Username:"));
		txtUsername = new JTextField();
		txtUsername.setEditable(false); // Không chỉnh sửa username
		add(txtUsername);

		add(new JLabel("Password (để trống nếu không đổi):"));
		txtPassword = new JPasswordField();
		add(txtPassword);

		add(new JLabel("Lương:"));
		txtSalary = new JTextField();
		add(txtSalary);

		add(new JLabel("Địa chỉ:"));
		txtAddress = new JTextField();
		add(txtAddress);

		add(new JLabel("Số điện thoại:"));
		txtPhone = new JTextField();
		add(txtPhone);

		add(new JLabel("Email:"));
		txtEmail = new JTextField();
		add(txtEmail);

		btnUpdate = new JButton("Sửa");
		btnExit = new JButton("Thoát");
		add(btnUpdate);
		add(btnExit);

		loadUserInfo();

		btnUpdate.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				updateUser();
			}
		});

		btnExit.addActionListener(e -> dispose());

		setVisible(true);
	}

	public JTextField getTxtName() {
		return txtName;
	}

	public void setTxtName(JTextField txtName) {
		this.txtName = txtName;
	}

	public JTextField getTxtBirth() {
		return txtBirth;
	}

	public void setTxtBirth(JTextField txtBirth) {
		this.txtBirth = txtBirth;
	}

	public JTextField getTxtGender() {
		return txtGender;
	}

	public void setTxtGender(JTextField txtGender) {
		this.txtGender = txtGender;
	}

	public JTextField getTxtUsername() {
		return txtUsername;
	}

	public void setTxtUsername(JTextField txtUsername) {
		this.txtUsername = txtUsername;
	}

	public JTextField getTxtSalary() {
		return txtSalary;
	}

	public void setTxtSalary(JTextField txtSalary) {
		this.txtSalary = txtSalary;
	}

	public JTextField getTxtAddress() {
		return txtAddress;
	}

	public void setTxtAddress(JTextField txtAddress) {
		this.txtAddress = txtAddress;
	}

	public JTextField getTxtPhone() {
		return txtPhone;
	}

	public void setTxtPhone(JTextField txtPhone) {
		this.txtPhone = txtPhone;
	}

	public JTextField getTxtEmail() {
		return txtEmail;
	}

	public void setTxtEmail(JTextField txtEmail) {
		this.txtEmail = txtEmail;
	}

	public JPasswordField getTxtPassword() {
		return txtPassword;
	}

	public void setTxtPassword(JPasswordField txtPassword) {
		this.txtPassword = txtPassword;
	}

	public JButton getBtnUpdate() {
		return btnUpdate;
	}

	public void setBtnUpdate(JButton btnUpdate) {
		this.btnUpdate = btnUpdate;
	}

	public JButton getBtnExit() {
		return btnExit;
	}

	public void setBtnExit(JButton btnExit) {
		this.btnExit = btnExit;
	}

	private void loadUserInfo() {
		for (Employee e : employeeManager.getAll()) {
			if (e.getUserId() == userId) {
				txtName.setText(e.getName());
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");// lấy ngày sinh = JdateChooser
					Date birthDate = sdf.parse(e.getBirth());
					dateChooser.setDate(birthDate);
				} catch (ParseException ex) {
					ex.printStackTrace();
				}
				txtGender.setText(e.getGender());
				txtUsername.setText(e.getUsername());
				txtSalary.setText(String.valueOf(e.getSalary()));
				txtAddress.setText(e.getAddress());
				txtPhone.setText(e.getPhone());
				txtEmail.setText(e.getEmail());
				break;
			}
		}
	}

	private void updateUser() {
		String name = txtName.getText().trim();
		String email = txtEmail.getText().trim();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String birth = sdf.format(dateChooser.getDate());
		String gender = txtGender.getText().trim();
		float salary = Float.parseFloat(txtSalary.getText().trim());
		String phone = txtPhone.getText().trim();
		String address = txtAddress.getText().trim();
		String password = new String(txtPassword.getPassword()).trim();

		boolean updateSuccess = false;

		if (roleID == 1) { // Admin / Employee
			Employee employee = new Employee();
			employee.setUserId(userId); // hoặc employee.setId(...)
			employee.setName(name);
			employee.setBirth(birth);
			employee.setGender(gender);
			employee.setSalary(salary);
			employee.setEmail(email);
			employee.setPhone(phone);
			employee.setAddress(address);
			if (!password.isEmpty()) {
				employee.setPassword(password); // chỉ cập nhật nếu có nhập
			}

			EmployeeManager em = new EmployeeManager();
			em.update(userId, employee);

		} else if (roleID == 2) { // Customer
			Customer customer = new Customer();
			customer.setUserId(userId);
			customer.setName(name);
			customer.setBirth(birth);
			customer.setGender(gender);
			customer.setEmail(email);
			customer.setPhoneNumner(phone);
			customer.setAddress(address);
			if (!password.isEmpty()) {
				customer.setPassword(password);
			}

			CustomerManager cm = new CustomerManager();
			cm.update(userId, customer);
		}

		JOptionPane.showMessageDialog(null, "Cập nhật thông tin thành công!");

	}
}
