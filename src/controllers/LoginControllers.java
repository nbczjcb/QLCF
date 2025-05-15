package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.security.SecureRandom;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import models.Users;
import services.ConnectSQL;
import views.login;

public class LoginControllers {
	private login loginui;
	private Users user;
	private String username;
	private String password;
	private Encryptor encryptor;
	private EmailSender emailSender;

	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final int LENGTH = 20;
	private static final SecureRandom random = new SecureRandom();

	public LoginControllers() {
		Connection connection = ConnectSQL.getConnected();
		loginui = new login();
		encryptor = new Encryptor();
		emailSender = new EmailSender();
		user = new Users() {

			@Override
			public String toString() {
				// TODO Auto-generated method stub
				return null;
			}
		};

		this.action();

	}

	public void action() {
		loginui.getLoginButton().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				username = loginui.getUsernameTF().getText();
				password = encryptor.xorDecrypt(loginui.getPasswordTF().getText());
				if (user.checkLogin(username, password)) {
					loginui.dispose();
					if (user.checkRole(username) != -1) {
						new DashboardControllers(user.checkRole(username), user.checkID(username));
					}
				} else {
					System.out.println("error");
					JOptionPane.showMessageDialog(null, "sai tài khoản hoặc mật khẩu.");
				}
			}
		});

		loginui.getRegisterButton().addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.println("clickedd");
				new RegisterController();
			}
		});

		loginui.getLblFogotPass().addMouseListener(new MouseListener() {

			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub

			}

			@Override
			public void mouseClicked(MouseEvent e) {
				String emailinput = JOptionPane.showInputDialog(null, "nhập địa chỉ email của tài khoản");

				if (emailinput != null && !emailinput.trim().isEmpty()) {
					String newpass = generateRandomString();
					try {

						try {
							Connection conn = ConnectSQL.getConnected();
							String query = "update userinfo set password = ? where email = ?";
							PreparedStatement ptsm = conn.prepareStatement(query);
							ptsm.setString(1, encryptor.xorEncrypt(newpass));
							ptsm.setString(2, emailinput);
							int excu = ptsm.executeUpdate();

							if (excu > 0) {
								System.out.println("Sửa thành công ");
							} else {
								System.out.println("Sửa bị lỗi");
							}
						} catch (SQLException e1) {
							System.out.println("lỗi điền thông tin");
							e1.printStackTrace();
						}

						String subject = "Đổi mật khẩu ứng dụng Neko";
						String content = "mật khẩu đã được thay đổi thành: " + newpass
								+ ". vui lòng không cho bên thứ 3 biết mật khẩu của bạn";

						emailSender.SendEmail(emailinput, subject, content);
						JOptionPane.showMessageDialog(null,
								"đã gửi email tới tài khoản " + emailinput + ", vui lòng kiểm tra mật khẩu mới");

					} catch (NumberFormatException ex) {
						JOptionPane.showMessageDialog(null, "gửi lỗi", "Lỗi", JOptionPane.ERROR_MESSAGE);
					}
				} else {
					JOptionPane.showMessageDialog(null, "không được để trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				}

			}
		});

	}

	public static String generateRandomString() {
		StringBuilder sb = new StringBuilder(LENGTH);
		for (int i = 0; i < LENGTH; i++) {
			int index = random.nextInt(CHARACTERS.length());
			sb.append(CHARACTERS.charAt(index));
		}
		return sb.toString();
	}

	public void showLoginScreen() {
		loginui.setVisible(true);
	}

}