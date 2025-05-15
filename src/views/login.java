package views;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;

public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField UsernameTF;
	private JPasswordField PasswordTF;
	private JPanel LoginPanel;
	private JLabel UsernameLabel;
	private JLabel PasswordLabel;
	private JButton LoginButton;
	private JPanel LogoPanel;

	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JButton btnLogin;
	private JPanel panelCenter;
	private Image backgroundImage;
	private JButton RegisterButton;
	private JLabel lblFogotPass;

	public login() {
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Logo\\L	ogo_vuong.png"));
		setTitle("Đăng nhập tài khoản");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1367, 744);

		// Tạo contentPane
		contentPane = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				if (backgroundImage != null) {
					// Vẽ hình ảnh nền cho toàn bộ contentPane
					g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
				}
			}
		};

		try {
			backgroundImage = ImageIO
					.read(new File("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\bg.jpg"));
		} catch (IOException e) {
			e.printStackTrace();
		}

		contentPane.setLayout(null);
		setContentPane(contentPane);

		LoginPanel = new JPanel();
		LoginPanel.setBackground(new Color(245, 245, 245, 180)); // Thêm độ trong suốt cho panel
		LoginPanel.setBounds(630, 156, 523, 362);
		contentPane.add(LoginPanel);
		LoginPanel.setLayout(null);

		UsernameTF = new JTextField();
		UsernameTF.setBackground(new Color(245, 245, 245));
		UsernameTF.setBounds(178, 56, 274, 24);
		LoginPanel.add(UsernameTF);
		UsernameTF.setColumns(10);

		PasswordTF = new JPasswordField();
		PasswordTF.setBackground(new Color(245, 245, 245));
		PasswordTF.setColumns(10);
		PasswordTF.setBounds(178, 178, 274, 20);
		LoginPanel.add(PasswordTF);

		UsernameLabel = new JLabel("Username\r\n");
		UsernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		UsernameLabel.setForeground(new Color(0, 0, 255));
		UsernameLabel.setBounds(21, 45, 88, 38);
		LoginPanel.add(UsernameLabel);
		UsernameTF.setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
		UsernameTF.setMargin(new Insets(0, 0, -2, 0));

		PasswordLabel = new JLabel("Password\r\n");
		PasswordLabel.setForeground(new Color(0, 0, 255));
		PasswordLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		PasswordLabel.setBounds(21, 165, 88, 38);
		LoginPanel.add(PasswordLabel);
		PasswordTF.setBorder(new MatteBorder(0, 0, 1, 0, Color.BLACK));
		PasswordTF.setMargin(new Insets(0, 0, -2, 0));

		LoginButton = new JButton("Đăng Nhập ");
		LoginButton.setBackground(new Color(255, 255, 255));
		LoginButton.setForeground(new Color(0, 100, 0));
		LoginButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		LoginButton.setBounds(34, 262, 211, 47);
		LoginPanel.add(LoginButton);

		RegisterButton = new JButton("Đăng ký ");
		RegisterButton.setForeground(new Color(0, 100, 0));
		RegisterButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		RegisterButton.setBackground(Color.WHITE);
		RegisterButton.setBounds(287, 262, 211, 47);
		LoginPanel.add(RegisterButton);

		lblFogotPass = new JLabel("Quên mật khẩu");
		lblFogotPass.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblFogotPass.setBounds(86, 223, 265, 29);
		LoginPanel.add(lblFogotPass);

		LogoPanel = new JPanel();
		LogoPanel.setBackground(new Color(255, 255, 255));
		LogoPanel.setBounds(150, 156, 367, 362);
		contentPane.add(LogoPanel);
		LogoPanel.setLayout(null);

		JLabel LogoIcon = new JLabel("Icon");
		LogoIcon.setBounds(-26, -13, 423, 434);
		LogoPanel.add(LogoIcon);
		LogoIcon.setHorizontalAlignment(SwingConstants.CENTER);
		LogoIcon.setIcon(new ImageIcon(login.class.getResource("/picture/Logo/Logo_vuong.png")));

		setVisible(true);
		setResizable(false);
		ImageIcon icon = new ImageIcon("src/picture/Logo_vuong.png");
	}

	public static void main(String[] args) {
		new login();
	}

	// Getters and Setters
	public JButton getLoginButton() {
		return LoginButton;
	}

	public void setLoginButton(JButton loginButton) {
		LoginButton = loginButton;
	}

	public JButton getRegisterButton() {
		return RegisterButton;
	}

	public void setRegisterButton(JButton registerButton) {
		RegisterButton = registerButton;
	}

	public JTextField getUsernameTF() {
		return UsernameTF;
	}

	public void setUsernameTF(JTextField usernameTF) {
		UsernameTF = usernameTF;
	}

	public JTextField getPasswordTF() {
		return PasswordTF;
	}

	public void setPasswordTF(JPasswordField passwordTF) {
		PasswordTF = passwordTF;
	}

	public JLabel getLblFogotPass() {
		return lblFogotPass;
	}

	public void setLblFogotPass(JLabel lblFogotPass) {
		this.lblFogotPass = lblFogotPass;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
