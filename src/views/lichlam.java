package views;

import java.awt.Color;
import java.awt.Desktop;
import java.net.URI;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

import services.ConnectSQL;

public class lichlam extends JPanel {

	private DefaultTableModel model;
	private JTable table;
	private Map<String, String[]> originalData = new HashMap<>();

	public lichlam(int roleid) {
		setLayout(null);

		JTextArea textArea = new JTextArea();
		textArea.setLineWrap(true);
		textArea.setWrapStyleWord(true);
		textArea.setBorder(BorderFactory.createTitledBorder("Ghi Chú"));
		String noteContent = "- Ca sáng bắt đầu từ 6g30.\n" + "- Ca chiều bắt đầu từ 12g.\n"
				+ "- Ca tối bắt đầu từ 5g.\n\n" + "- Nếu có sự thay đổi về lịch thì điền lại vào form đăng ký lịch\n"
				+ "và phải điền lịch mới trước khi qua 5g chiều Chủ Nhật.";
		textArea.setText(noteContent);
		JScrollPane textAreaScrollPane = new JScrollPane(textArea);
		textAreaScrollPane.setBounds(130, 50, 860, 80);
		add(textAreaScrollPane);

		String[] columnNames = { "Buổi", "Thứ 2", "Thứ 3", "Thứ 4", "Thứ 5", "Thứ 6", "Thứ 7", "Chủ nhật" };
		model = new DefaultTableModel(columnNames, 0);

		table = new JTable(model);
		table.getColumnModel().getColumn(0).setPreferredWidth(200);
		for (int i = 1; i < table.getColumnCount(); i++) {
			table.getColumnModel().getColumn(i).setPreferredWidth(200);
		}
		table.setRowHeight(40);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(130, 210, 886, 148);
		add(scrollPane);

		loadLichLamData();

		JButton formButton = new JButton("Đăng ký lịch làm");
		formButton.setBackground(Color.WHITE);
		formButton.setBounds(360, 440, 150, 30);
		formButton.addActionListener(e -> {
			try {
				String formURL = "http://127.0.0.1:5500/test/test.html";
				Desktop.getDesktop().browse(new URI(formURL));
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(null, "Không thể mở Google Form.");
			}
		});
		add(formButton);

		JButton updateButton = new JButton("Update");
		updateButton.setBackground(Color.WHITE);
		updateButton.setBounds(530, 440, 150, 30);
		updateButton.addActionListener(e -> updateLichLam());

		if (roleid == 1) {
			add(updateButton);
		}
	}

	private void loadLichLamData() {
		try (Connection conn = ConnectSQL.getConnected()) {
			String query = "SELECT * FROM lichlam";
			PreparedStatement stmt = conn.prepareStatement(query);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				String buoi = rs.getString("buổi");
				String[] rowData = new String[8];
				rowData[0] = buoi;
				for (int i = 1; i < 8; i++) {
					rowData[i] = rs.getString(i + 1);
				}
				model.addRow(rowData);
				originalData.put(buoi, rowData.clone());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void updateLichLam() {
		try (Connection conn = ConnectSQL.getConnected()) {
			if (conn == null) {
				JOptionPane.showMessageDialog(null, "Không thể kết nối đến cơ sở dữ liệu.");
				return;
			}

			String query = "UPDATE lichlam SET [thứ 2] = ?, [thứ 3] = ?, [thứ 4] = ?, [thứ 5] = ?, [thứ 6] = ?, [thứ 7] = ?, [chủ nhật] = ? WHERE TRIM([buổi]) = ?";
			try (PreparedStatement stmt = conn.prepareStatement(query)) {
				for (int row = 0; row < table.getRowCount(); row++) {
					String buoi = table.getValueAt(row, 0).toString().trim();
					String[] oldData = originalData.get(buoi);
					boolean isChanged = false;
					for (int col = 1; col < 8; col++) {
						String newValue = table.getValueAt(row, col) != null
								? table.getValueAt(row, col).toString().trim()
								: "";
						if (!newValue.equals(oldData[col])) {
							isChanged = true;
							oldData[col] = newValue;
						}
					}
					if (!isChanged)
						continue;

					for (int col = 1; col < 8; col++) {
						stmt.setString(col, oldData[col]);
					}
					stmt.setString(8, buoi);
					stmt.executeUpdate();
				}
			}
			JOptionPane.showMessageDialog(null, "Cập nhật dữ liệu thành công.");
		} catch (Exception ex) {
			ex.printStackTrace();
			JOptionPane.showMessageDialog(null, "Lỗi kết nối hoặc cập nhật dữ liệu.");
		}
	}
}
