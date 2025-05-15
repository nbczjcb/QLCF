package views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import services.ConnectSQL;

public class order extends JPanel {
	private JPanel menuPanel;
	private JTable billTable;
	private DefaultTableModel billModel;
	private JTextField totalField; // JTextField để hiển thị tổng tiền

	public order() {
		setLayout(new BorderLayout());

		// Tạo bảng hóa đơn
		String[] columns = { "Tên Món", "Giá Món", "Số Lượng" };
		billModel = new DefaultTableModel(columns, 0);
		billTable = new JTable(billModel);
		JScrollPane billScrollPane = new JScrollPane(billTable);

		// Tạo panel thực đơn và sử dụng GridLayout để sắp xếp 3 món mỗi hàng
		menuPanel = new JPanel();
		menuPanel.setLayout(new GridLayout(0, 3, 10, 10)); // 0 hàng và 3 cột, với khoảng cách 10px giữa các món

		// Tạo một vài món đồ uống mẫu
		ArrayList<MenuItem> menuItems = new ArrayList<>();
		menuItems.add(new MenuItem("Cà Phê",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\cf.jpg"), 50000));
		menuItems.add(new MenuItem("Trà Sữa",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà sữa.jpg"),
				40000));
		menuItems.add(new MenuItem("Sinh Tố bơ",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\sinh tố bơ.jpg"),
				60000));
		menuItems.add(new MenuItem("Trà Gừng",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà gừng.jpg"),
				45000));
		menuItems.add(new MenuItem("Nước Ép Cà Chua",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép cà chua.jpg"),
				55000));
		menuItems.add(new MenuItem("Nước Ép Cam",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép cam.jpg"),
				35000));
		menuItems.add(new MenuItem("Nước Ép Táo",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép táo.jpg"),
				40000));
		menuItems.add(new MenuItem("Nước ép xoài",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép xòa.jpg"),
				55000));
		menuItems.add(new MenuItem("Trà Xanh",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà xanh.jpg"),
				45000));
		menuItems.add(new MenuItem("Trà Oolong",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà olong.jpg"),
				50000));
		menuItems.add(new MenuItem("Matcha Latte",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\match latte.jpg"),
				65000));
		menuItems.add(new MenuItem("Cacao",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\cacao.jpg"), 45000));
		menuItems.add(new MenuItem("Sinh Tố Dưa Hấu",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\sinh tố dưa hấu.jpg"),
				50000));
		menuItems.add(new MenuItem("Bạc Xỉu",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\bạc xỉu.jpg"),
				40000));
		menuItems.add(new MenuItem("Lemon Tea",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước chanh.jpg"),
				35000));

		// Thêm 10 món mới vào thực đơn
		menuItems.add(new MenuItem("Cà Phê Đen",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\cf đen.jpg"), 50000));
		menuItems.add(new MenuItem("Cà Phê Kem",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\cà phê kem.jpg"),
				55000));
		menuItems.add(new MenuItem("Cà Phê Đá Xay",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\cà phê đá xay.jpg"),
				60000));
		menuItems.add(new MenuItem("Trà Đào",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà đào.jpg"),
				40000));
		menuItems.add(new MenuItem("Trà Cam Sả",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà cam sả.jpg"),
				45000));
		menuItems.add(new MenuItem("Trà Hoa Cúc",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà hoa cúc.jpg"),
				35000));
		menuItems.add(new MenuItem("Nước Ép Lựu",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép lựu.jpg"),
				45000));
		menuItems.add(new MenuItem("Sinh Tố Dứa",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\sinh tố dứa.jpg"),
				55000));
		menuItems.add(new MenuItem("Trà Bạc Hà",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\trà bạc hà.jpg"),
				50000));
		menuItems.add(new MenuItem("Nước Ép Dưa Leo",
				new ImageIcon("E:\\dev\\PJ_Java\\test_pj\\Javaswingnew\\src\\picture\\Background\\nước ép dưa leo.jpg"),
				40000));

		// Thêm các món vào panel thực đơn
		for (MenuItem item : menuItems) {
			JPanel itemPanel = new JPanel();
			itemPanel.setLayout(new BorderLayout());

			// Thay đổi cách hiển thị hình ảnh để nó không bị mất
			ImageIcon scaledImage = scaleImage(item.getImage(), 90, 90); // Điều chỉnh kích thước ảnh cho phù hợp
			JLabel itemImageLabel = new JLabel(scaledImage);
			itemImageLabel.setPreferredSize(new Dimension(90, 90)); // Kích thước ảnh cố định vừa phải

			JLabel itemLabel = new JLabel(item.getName());
			itemLabel.setHorizontalAlignment(SwingConstants.CENTER); // Căn giữa tên món

			itemPanel.add(itemImageLabel, BorderLayout.NORTH); // Hình ảnh ở trên
			itemPanel.add(itemLabel, BorderLayout.CENTER); // Tên món ở dưới ảnh
			itemPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
			itemPanel.setPreferredSize(new Dimension(150, 180)); // Kích thước itemPanel vừa phải

			itemPanel.addMouseListener(new java.awt.event.MouseAdapter() {
				public void mouseClicked(java.awt.event.MouseEvent evt) {
					addItemToBill(item);
				}
			});

			menuPanel.add(itemPanel);
		}

		// Tạo split panel
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(menuPanel), billScrollPane);
		splitPane.setDividerLocation(400);
		add(splitPane, BorderLayout.CENTER);

		// Tạo panel cho nút Tổng và JTextField
		JPanel totalPanel = new JPanel();
		totalPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

		// Nút Thanh toán
		JButton totalButton = new JButton("thanh toán");
		totalButton.setBackground(new Color(60, 179, 113));
		totalButton.addActionListener(e -> calculateBill()); // Gọi hàm tính tổng khi nhấn nút

		// Nút Reset bảng
		JButton resetButton = new JButton("Reset");
		resetButton.setBackground(new Color(60, 179, 113));
		resetButton.addActionListener(e -> resetBill()); // Gọi hàm reset khi nhấn nút

		// Nút Giảm số lượng
		JButton decreaseButton = new JButton("Giảm Số Lượng");
		decreaseButton.setBackground(new Color(60, 179, 113));
		decreaseButton.addActionListener(e -> decreaseQuantity()); // Gọi hàm giảm số lượng khi nhấn nút

		// JTextField để hiển thị tổng tiền
		totalField = new JTextField(15);
		totalField.setEditable(false); // Không cho phép chỉnh sửa

		totalPanel.add(resetButton);
		totalPanel.add(decreaseButton); // Thêm nút Giảm vào panel
		totalPanel.add(totalButton);
		totalPanel.add(totalField);

		// Đặt panel tổng vào dưới cùng của cửa sổ
		add(totalPanel, BorderLayout.SOUTH);
	}

	private ImageIcon scaleImage(ImageIcon icon, int width, int height) {
		// Điều chỉnh kích thước ảnh để không bị mất chi tiết
		Image img = icon.getImage();
		Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		return new ImageIcon(scaledImg);
	}

	private void addItemToBill(MenuItem item) {
		// Thêm món vào bảng hóa đơn
		int rowCount = billModel.getRowCount();
		boolean found = false;
		for (int i = 0; i < rowCount; i++) {
			String itemName = (String) billModel.getValueAt(i, 0);
			if (itemName != null && itemName.equals(item.getName())) { // Check if itemName is not null
				int quantity = (int) billModel.getValueAt(i, 2);
				billModel.setValueAt(quantity + 1, i, 2);
				found = true;
				break;
			}
		}
		if (!found) {
			billModel.addRow(new Object[] { item.getName(), item.getPrice(), 1 });
		}
	}

	private void decreaseQuantity() {
		int selectedRow = billTable.getSelectedRow();
		if (selectedRow >= 0) {
			int currentQuantity = (int) billModel.getValueAt(selectedRow, 2);
			if (currentQuantity > 1) {
				billModel.setValueAt(currentQuantity - 1, selectedRow, 2); // Giảm số lượng đi 1
			} else {
				billModel.removeRow(selectedRow); // Xóa món nếu số lượng giảm về 0
			}
			calculateBill(); // Cập nhật tổng tiền sau khi giảm số lượng
		} else {
			JOptionPane.showMessageDialog(this, "Vui lòng chọn một món để giảm số lượng!", "Thông báo",
					JOptionPane.WARNING_MESSAGE);
		}
	}

	private void calculateBill() {
		int rowCount = billModel.getRowCount();
		int total = 0;
		StringBuilder billContent = new StringBuilder();
		billContent.append("Quán Cafe\n");
		billContent.append("----------------------------------\n");
		billContent.append("Tên Món\tSố Lượng\tĐơn Giá\tThành Tiền\n");

		for (int i = 0; i < rowCount; i++) {
			String itemName = (String) billModel.getValueAt(i, 0);
			int price = (int) billModel.getValueAt(i, 1);
			int quantity = (int) billModel.getValueAt(i, 2);
			int itemTotal = price * quantity;
			total += itemTotal;
			billContent.append(itemName + "\t" + quantity + "\t" + price + "\t" + itemTotal + "\n");
		}

		billContent.append("----------------------------------\n");
		billContent.append("Tổng: " + String.format("%,d VND", total) + "\n");

		totalField.setText(String.format("%,d VND", total));
		addDB(total);

		int response = JOptionPane.showConfirmDialog(this, "Bạn có muốn in hóa đơn không?", "Xác nhận",
				JOptionPane.YES_NO_OPTION);
		if (response == JOptionPane.YES_OPTION) {
			saveBillToFile(billContent.toString());
			printBill(billContent.toString());
		}
	}

	private void saveBillToFile(String content) {
		LocalDate currentDate = LocalDate.now();
		String date = currentDate.toString();
		try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("bill" + date + ".txt")))) {
			out.println(content);
			int responsegobill = JOptionPane.showConfirmDialog(this, "Hóa đơn đã được lưu vào file", "Thông báo",
					JOptionPane.YES_NO_OPTION);
			if (responsegobill == JOptionPane.YES_OPTION) {
				try {
					File file = new File("bill" + date + ".txt");
					if (file.exists()) {
						Desktop.getDesktop().open(file);
					} else {
						System.out.println("Tệp tin không tồn tại!");
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Lỗi khi lưu hóa đơn", "Lỗi", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void printBill(String content) {
		PrinterJob job = PrinterJob.getPrinterJob();
		job.setPrintable(new Printable() {
			@Override
			public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
				if (pageIndex > 0) {
					return NO_SUCH_PAGE;
				}
				g.drawString(content, 100, 100);
				return PAGE_EXISTS;
			}
		});

		if (job.printDialog()) {
			try {
				job.print();
			} catch (PrinterException e) {
				e.printStackTrace();
			}
		}
	}

	private void resetBill() {
		// Xóa tất cả các hàng trong bảng billTable
		int rowCount = billModel.getRowCount();
		for (int i = rowCount - 1; i >= 0; i--) {
			billModel.removeRow(i);
		}

		// Xóa tổng tiền trong JTextField
		totalField.setText("");
	}

	public void addDB(double total) {
		try {
			Connection conn = ConnectSQL.getConnected();

			// tự động thêm id = maxid +1
			String queryID1 = "SELECT MAX(revenueid) AS max_id FROM revenue";//của bảng revenue
			String queryID2 = "SELECT MAX(revenueID) AS max_id FROM revenueFood";//của bảng revenue food
			PreparedStatement ptsmID1 = conn.prepareStatement(queryID1);
			ResultSet rs1 = ptsmID1.executeQuery();
			
			PreparedStatement ptsmID2 = conn.prepareStatement(queryID2);
			ResultSet rs2 = ptsmID2.executeQuery();

			int id_revenue = 0;
			int id_revenueFood = 0;
			while (rs1.next()) {
				id_revenue = rs1.getInt("max_id") + 1;
				System.out.println(id_revenue);

			}
			
			while (rs2.next()) {
				id_revenueFood = rs2.getInt("max_id") + 1;
				System.out.println(id_revenueFood);

			}


			// lấy thời gian thực hiện bill
			LocalDate currentDate = LocalDate.now();
			String date = currentDate.toString();

			// tạo query sql nhập thông tin vào sql bảng revenue
			String query1 = "INSERT INTO revenue (revenueid, date, totalrevenue) VALUES (?, ? ,?)";
			PreparedStatement ptsm1 = conn.prepareStatement(query1);

			ptsm1.setInt(1, id_revenue);
			ptsm1.setString(2, date);
			ptsm1.setDouble(3, total);
			ptsm1.executeUpdate();
			
			
			String query2 = "INSERT INTO revenueFood (revenueID, nameFood, revenue) VALUES (?, ? ,?)";
			PreparedStatement ptsm2 = conn.prepareStatement(query2);
			
	        for (int i = 0; i < billModel.getRowCount(); i++) {
	            String nameFood = billModel.getValueAt(i, billModel.findColumn("Tên Món")).toString();
	            double price = Double.parseDouble(billModel.getValueAt(i, billModel.findColumn("Giá Món")).toString());
	            int quantity = Integer.parseInt(billModel.getValueAt(i, billModel.findColumn("Số Lượng")).toString());
	            double revenue = price * quantity;
	            
	            ptsm2.setInt(1, id_revenueFood);
	            ptsm2.setString(2, nameFood);
	            ptsm2.setDouble(3, revenue);
	            ptsm2.executeUpdate();
	        }

			// kiểm tra cập nhật
			int row1 = ptsm1.executeUpdate();
			int row2 = ptsm2.executeUpdate();

			if ((row1 > 0) && (row2 > 0)) {
				System.out.println(" Update Suscessfull");

			} else {
				System.out.println(" Add Error ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		

	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("Order");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(800, 600);
			frame.setLocationRelativeTo(null);
			frame.getContentPane().add(new order());
			frame.setVisible(true);
		});
	}
}

class MenuItem {
	private String name;
	private ImageIcon image;
	private int price;

	public MenuItem(String name, ImageIcon image, int price) {
		this.name = name;
		this.image = image;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public ImageIcon getImage() {
		return image;
	}

	public int getPrice() {
		return price;
	}
}
