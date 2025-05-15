package views;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controllers.EmployeeControllers;
import controllers.ProductControllers;
import controllers.RevenueControllers;
import models.Product_Manager;
import models.Revenue;
import models.revenueFood;

public class DashboardAdminUser extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel MenuPanel;
	private JPanel OrderBtn;

	private JLabel OrderText;
	private JPanel userBtn;

	private JLabel userText;
	private JPanel ProductBtn;

	private JLabel ProductText;
	private JPanel SalaryBtn;

	private JLabel SalaryText;
	private JPanel CalenderBtn;

	private JLabel CalenderText;
	private JPanel Logoutbtn;
	private JLabel LogoutText;
	private JPanel LayoutMain;
	private JPanel panel;
	private int roleid;
	private CardLayout cardlayout;
	private ProductControllers productControllers;
	private ProductUI productUI;
	private Product_Manager product_Manager;
	private RevenueControllers rvControllers;
	private BarChartExample chartExample;
	private Revenue rvmodel;
	private revenueFood rvfmodel;
	private int iDuser;
	private JButton btnInfo;

	/**
	 * Create the frame.
	 */
	public DashboardAdminUser(int roleid, int IDuser) {
		this.roleid = roleid;
		this.iDuser = IDuser;
		this.chartExample = new BarChartExample();
		this.rvmodel = new Revenue();
		this.rvfmodel = new revenueFood();
		this.rvControllers = new RevenueControllers(rvmodel, rvfmodel, chartExample);

		productUI = new ProductUI();
		product_Manager = new Product_Manager();
		productControllers = new ProductControllers(productUI, product_Manager);
		setIconImage(Toolkit.getDefaultToolkit()
				.getImage("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Logo\\Logo_tron.png"));
		setTitle("Welcome!");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(0, 0, 1500, 1200);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 64, 64));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		MenuPanel = new JPanel();
		MenuPanel.setBackground(new Color(255, 250, 240));
		MenuPanel.setBounds(10, 0, 239, 845);
		contentPane.add(MenuPanel);
		MenuPanel.setLayout(null);

		OrderBtn = new JPanel();
		OrderBtn.setBackground(new Color(255, 228, 225));
		OrderBtn.setBounds(10, 30, 222, 58);
		MenuPanel.add(OrderBtn);
		OrderBtn.setLayout(null);

		OrderText = new JLabel("Trang Chủ\r\n");
		OrderText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		OrderText.setForeground(new Color(0, 0, 255));
		OrderText.setBounds(0, 0, 222, 58);
		OrderText.setHorizontalAlignment(SwingConstants.CENTER);
		OrderBtn.add(OrderText);

		userBtn = new JPanel();
		userBtn.setLayout(null);
		userBtn.setBackground(new Color(255, 228, 225));
		userBtn.setBounds(10, 174, 222, 58);
		MenuPanel.add(userBtn);

		userText = new JLabel("Nhân Viên\r\n");
		userText.setHorizontalAlignment(SwingConstants.CENTER);
		userText.setForeground(Color.BLUE);
		userText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		userText.setBounds(0, 0, 222, 58);
		userBtn.add(userText);

		ProductBtn = new JPanel();
		ProductBtn.setLayout(null);
		ProductBtn.setBackground(new Color(255, 228, 225));
		ProductBtn.setBounds(10, 315, 222, 58);
		MenuPanel.add(ProductBtn);

		ProductText = new JLabel("Quản lý Sản Phẩm");
		ProductText.setHorizontalAlignment(SwingConstants.CENTER);
		ProductText.setForeground(Color.BLUE);
		ProductText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		ProductText.setBounds(0, 0, 222, 58);
		ProductBtn.add(ProductText);

		SalaryBtn = new JPanel();
		SalaryBtn.setLayout(null);
		SalaryBtn.setBackground(new Color(255, 228, 225));
		SalaryBtn.setBounds(10, 456, 222, 58);
		MenuPanel.add(SalaryBtn);

		Logoutbtn = new JPanel();// dang xuat
		Logoutbtn.setLayout(null);
		Logoutbtn.setBackground(new Color(255, 228, 225));
		Logoutbtn.setBounds(10, 727, 222, 58);
		MenuPanel.add(Logoutbtn);

		SalaryText = new JLabel("Quản lý Doanh Thu\r\n ");
		SalaryText.setHorizontalAlignment(SwingConstants.CENTER);
		SalaryText.setForeground(Color.BLUE);
		SalaryText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		SalaryText.setBounds(0, 0, 222, 58);
		SalaryBtn.add(SalaryText);

		CalenderBtn = new JPanel();
		CalenderBtn.setLayout(null);
		CalenderBtn.setBackground(new Color(255, 228, 225));
		CalenderBtn.setBounds(10, 600, 222, 58);
		MenuPanel.add(CalenderBtn);

		CalenderText = new JLabel("Quản lý Lịch Làm");
		CalenderText.setHorizontalAlignment(SwingConstants.CENTER);
		CalenderText.setForeground(Color.BLUE);
		CalenderText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		CalenderText.setBounds(0, 0, 222, 58);
		CalenderBtn.add(CalenderText);

		LogoutText = new JLabel("Đăng Xuất \r\n");
		LogoutText.setHorizontalAlignment(SwingConstants.CENTER);
		LogoutText.setForeground(new Color(255, 0, 0));
		LogoutText.setFont(new Font("Tahoma", Font.PLAIN, 20));
		LogoutText.setBounds(0, 0, 212, 58);
		Logoutbtn.add(LogoutText);

		LayoutMain = new JPanel();
		LayoutMain.setBounds(255, 46, 1200, 735);
		contentPane.add(LayoutMain);
		cardlayout = new CardLayout(0, 0);
		LayoutMain.setLayout(cardlayout);

		LayoutMain.add("1", new order());

		EmployeeControllers emp_control = new EmployeeControllers();
		LayoutMain.add("2", emp_control.getEmployeeUI());

		LayoutMain.add("3", productControllers.getProductUI());

		LayoutMain.add("4", rvControllers.getRevenueViews());

		LayoutMain.add("5", new lichlam(roleid));

		BlockLayout blockLayout = new BlockLayout();
		LayoutMain.add("6", blockLayout);
		blockLayout.setLayout(null);

		JLabel lblNewLabel = new JLabel("Bạn không có chức năng này");
		lblNewLabel.setBounds(198, 247, 575, 129);
		blockLayout.add(lblNewLabel);

		btnInfo = new JButton("Account");
		btnInfo.setBackground(new Color(255, 255, 255));
		btnInfo.setBounds(1401, 0, 85, 36);
		contentPane.add(btnInfo);

		panel = new JPanel();

		if (roleid != 1) {
			SalaryBtn.setVisible(false);
			SalaryText.setVisible(false);
			userBtn.setVisible(false);
			userText.setVisible(false);

			OrderBtn.setBounds(10, 127, 222, 58);
			OrderText.setBounds(0, 0, 220, 58);
			CalenderBtn.setBounds(10, 500, 222, 58);
			CalenderText.setBounds(0, 0, 220, 58);
		}

		setVisible(true);
	}

	public JPanel getLayoutMain() {
		return LayoutMain;
	}

	public CardLayout getCardlayout() {
		return cardlayout;
	}

	public JLabel getHomeText() {
		return OrderText;
	}

	public void setHomeText(JLabel homeText) {
		OrderText = homeText;
	}

	public JLabel getUserText() {
		return userText;
	}

	public void setUserText(JLabel userText) {
		this.userText = userText;
	}

	public JLabel getProductText() {
		return ProductText;
	}

	public void setProductText(JLabel productText) {
		ProductText = productText;
	}

	public JLabel getCalendertext() {
		return CalenderText;
	}

	public void setCalendertext(JLabel calendertext) {
		CalenderText = calendertext;
	}

	public JLabel getSalaryText() {
		return SalaryText;
	}

	public void setSalaryText(JLabel salaryText) {
		SalaryText = salaryText;
	}

	public JPanel getOrderBtn() {
		return OrderBtn;
	}

	public void setOrderBtn(JPanel orderBtn) {
		OrderBtn = orderBtn;
	}

	public JLabel getOrderText() {
		return OrderText;
	}

	public void setOrderText(JLabel orderText) {
		OrderText = orderText;
	}

	public JPanel getLogoutbtn() {
		return Logoutbtn;
	}

	public void setLogoutbtn(JPanel logoutbtn) {
		Logoutbtn = logoutbtn;
	}

	public JLabel getLogoutText() {
		return LogoutText;
	}

	public void setLogoutText(JLabel logoutText) {
		LogoutText = logoutText;
	}

	public int getiDuser() {
		return iDuser;
	}

	public JButton getBtnInfo() {
		return btnInfo;
	}

	public void setBtnInfo(JButton btnInfo) {
		this.btnInfo = btnInfo;
	}

}
