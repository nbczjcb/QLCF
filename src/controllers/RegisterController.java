package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import models.Customer;
import services.ConnectSQL;
import views.dangky;

public class RegisterController {

	private dangky dangky;
	private Encryptor encryptor;

	public RegisterController() {
		this.dangky = new dangky();
		encryptor = new Encryptor();
		sloveAction();
	}

	public void sloveAction() {
		dangky.getRegisterButton().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				int id = 0;
				String name = dangky.getNameField().getText();
				int role_id = (int) dangky.getPickroleSP().getValue();
				String email = dangky.getEmailField().getText();
				String username = dangky.getUsernameField().getText();
				String password = new String(dangky.getPasswordField().getPassword());
				String confirmPassword = new String(dangky.getConfirmPasswordField().getPassword());

				boolean agreedToTerms = dangky.getAgreeterm_check().isSelected();

				if (name.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()
						|| confirmPassword.isEmpty() || dangky.getBirthDateField().getDate() == null) {
					JOptionPane.showMessageDialog(dangky, "Vui lòng điền đầy đủ thông tin!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				} else if (!password.equals(confirmPassword)) {
					JOptionPane.showMessageDialog(dangky, "Mật khẩu không khớp!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				} else if (!agreedToTerms) {
					JOptionPane.showMessageDialog(dangky, "Vui lòng đồng ý với các điều khoản sử dụng!", "Lỗi",
							JOptionPane.ERROR_MESSAGE);
				} else {
					// thêm giá trị ngày sinh sau vì check null của birthdatefield
					Date birthDate = dangky.getBirthDateField().getDate();
					SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
					String birth = dateFormat.format(birthDate);
					password = encryptor.xorEncrypt(password);
					Customer log = new Customer(id, name, birth, "NULL", role_id, username, password, "", "", email);
					JOptionPane.showMessageDialog(dangky, "Đăng ký thành công!", "Thông báo",
							JOptionPane.INFORMATION_MESSAGE);
					create(log);

					dangky.dispose();

				}
			}
		});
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

	public void create(Customer c) {
		try {
			Connection conn = ConnectSQL.getConnected();

			// kiểm tra tồn tại username trùng lặp
			String checkUsernameQuery = "SELECT COUNT(*) FROM userinfo WHERE username = ?";
			PreparedStatement checkStmt = conn.prepareStatement(checkUsernameQuery);
			checkStmt.setString(1, c.getUsername());
			ResultSet checkResult = checkStmt.executeQuery();

			if (checkResult.next() && checkResult.getInt(1) > 0) {
				JOptionPane.showMessageDialog(dangky, "Tên người dùng đã tồn tại. Vui lòng chọn tên khác!", "Lỗi",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// tự động thêm id
			String queryID = "SELECT MAX(user_id) AS max_id FROM userinfo";
			PreparedStatement ptsm2 = conn.prepareStatement(queryID);
			ResultSet rs = ptsm2.executeQuery();

			int id = 0;
			while (rs.next()) {
				id = rs.getInt("max_id") + 1;
				System.out.println(id);

			}

			// tạo người dùng
			String query = "INSERT INTO userinfo (user_id, lastname, birth ,username, password, role_id, email) VALUES (?, ?, ?, ?, ?, ?, ?);";
			PreparedStatement ptsm = conn.prepareStatement(query);

			ptsm.setInt(1, id);
			ptsm.setString(2, c.getName());
			ptsm.setString(3, c.getBirth());
			ptsm.setString(4, c.getUsername());
			ptsm.setString(5, c.getPassword());
			ptsm.setInt(6, c.getRole_id());
			ptsm.setString(7, c.getEmail());
			ptsm.executeUpdate();

			int row = ptsm.executeUpdate();

			if (row > 0) {
				System.out.println(" Update Suscessfull");

			} else {
				System.out.println(" Add Error ");
			}
		} catch (SQLException e) {

		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				new RegisterController();
			}
		});
	}

}
