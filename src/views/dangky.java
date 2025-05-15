package views;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import com.toedter.calendar.JDateChooser;

public class dangky extends JFrame {
	private JTextField UsernameField;
	private JTextField nameField;
	private JTextField emailField;
	private JPasswordField passwordField;
	private JPasswordField confirmPasswordField;
	private JDateChooser birthDateField;
	private JButton registerButton;
	private JCheckBox agreeterm_check;
	private JSpinner pickroleSP;

	public dangky() {
		dangki();
	}

	public void dangki() {
		// Tạo cửa sổ JFrame
		setTitle("Đăng Ký Tài Khoản");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(550, 450);
		setLocationRelativeTo(null);

		// Tạo JPanel tùy chỉnh để hiển thị hình ảnh nền
		JPanel panel = new BackgroundPanel();

		// Các thành phần giao diện
		JLabel nameLabel = new JLabel("Họ và tên: ");
		nameLabel.setBounds(54, 10, 95, 35);
		nameLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		nameField = new JTextField();
		nameField.setBounds(203, 12, 238, 35);

		JLabel emailLabel = new JLabel("Email: ");
		emailLabel.setBounds(54, 58, 113, 35);
		emailLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		emailField = new JTextField();
		emailField.setBounds(203, 60, 238, 35);

		JLabel UsernameLabel = new JLabel("Tên đăng nhập: ");
		UsernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		UsernameLabel.setBounds(54, 103, 133, 35);
		panel.add(UsernameLabel);
		UsernameField = new JTextField();
		UsernameField.setBounds(203, 105, 238, 35);
		panel.add(UsernameField);

		JLabel passwordLabel = new JLabel("Mật khẩu: ");
		passwordLabel.setBounds(54, 148, 95, 35);
		passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		passwordField = new JPasswordField();
		passwordField.setBounds(203, 150, 238, 35);

		JLabel confirmPasswordLabel = new JLabel("Xác nhận mật khẩu: ");
		confirmPasswordLabel.setBounds(54, 193, 133, 35);
		confirmPasswordLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		confirmPasswordField = new JPasswordField();
		confirmPasswordField.setBounds(203, 195, 238, 35);

		JLabel birthDateLabel = new JLabel("Ngày sinh: ");
		birthDateLabel.setBounds(54, 236, 95, 35);
		birthDateLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
		birthDateField = new JDateChooser();
		birthDateField.setBounds(203, 238, 238, 35);

		JLabel pickRoleLabel = new JLabel("Pick Role: ");
		pickRoleLabel.setBounds(54, 280, 95, 35);
		pickRoleLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));

		pickroleSP = new JSpinner(new SpinnerNumberModel(0, 0, 2, 1));
		pickroleSP.setBounds(203, 280, 50, 35);

		JLabel noteJLabel = new JLabel("1: admin ; 2: employeer");
		noteJLabel.setBounds(270, 275, 175, 45);
		noteJLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));

		agreeterm_check = new JCheckBox("đồng ý với điều khoản của của chúng tôi");
		agreeterm_check.setFont(new Font("Tahoma", Font.PLAIN, 13));
		agreeterm_check.setBounds(105, 330, 273, 27);
		panel.add(agreeterm_check);

		registerButton = new JButton("Đăng ký");
		registerButton.setBounds(122, 370, 238, 35);
		registerButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		panel.setLayout(null);

		// Thêm các thành phần vào panel
		panel.add(nameLabel);
		panel.add(nameField);
		panel.add(emailLabel);
		panel.add(emailField);
		panel.add(passwordLabel);
		panel.add(passwordField);
		panel.add(confirmPasswordLabel);
		panel.add(confirmPasswordField);
		panel.add(birthDateLabel);
		panel.add(birthDateField);
		panel.add(registerButton);
		panel.add(pickRoleLabel);
		panel.add(pickroleSP);
		panel.add(noteJLabel);

		// Thêm panel vào cửa sổ
		getContentPane().add(panel);

		// Hiển thị cửa sổ
		setVisible(true);

	}

	class BackgroundPanel extends JPanel {
		private Image backgroundImage;

		public BackgroundPanel() {
			// Tải hình ảnh nền (chú ý đường dẫn hình ảnh)
			backgroundImage = new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\bg.jpg")
					.getImage();
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			// Vẽ hình nền
			g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
		}
	}

	public JTextField getUsernameField() {
		return UsernameField;
	}

	public void setUsernameField(JTextField usernameField) {
		UsernameField = usernameField;
	}

	public JTextField getNameField() {
		return nameField;
	}

	public void setNameField(JTextField nameField) {
		this.nameField = nameField;
	}

	public JTextField getEmailField() {
		return emailField;
	}

	public void setEmailField(JTextField emailField) {
		this.emailField = emailField;
	}

	public JPasswordField getPasswordField() {
		return passwordField;
	}

	public void setPasswordField(JPasswordField passwordField) {
		this.passwordField = passwordField;
	}

	public JPasswordField getConfirmPasswordField() {
		return confirmPasswordField;
	}

	public void setConfirmPasswordField(JPasswordField confirmPasswordField) {
		this.confirmPasswordField = confirmPasswordField;
	}

	public JDateChooser getBirthDateField() {
		return birthDateField;
	}

	public void setBirthDateField(JDateChooser birthDateField) {
		this.birthDateField = birthDateField;
	}

	public JCheckBox getAgreeterm_check() {
		return agreeterm_check;
	}

	public void setAgreeterm_check(JCheckBox agreeterm_check) {
		this.agreeterm_check = agreeterm_check;
	}

	public JSpinner getPickroleSP() {
		return pickroleSP;
	}

	public void setPickroleSP(JSpinner pickroleSP) {
		this.pickroleSP = pickroleSP;
	}

	public JButton getRegisterButton() {
		return registerButton;
	}

	public void setRegisterButton(JButton registerButton) {
		this.registerButton = registerButton;
	}

	public static void main(String[] args) {
		new dangky();
	}
}
