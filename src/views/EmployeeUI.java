package views;

import java.awt.Color;
import java.awt.Font;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

public class EmployeeUI extends JPanel {
	private JRadioButton rdbSex1;
	private JRadioButton rdbSex2;
	private ButtonGroup sexGroup;
	private JLabel lnName;
	private JLabel lbbirth;
	private JLabel lbAddress;
	private JLabel lbPhone;
	private JLabel lbSex;
	private JTextField textName;
	private JDateChooser textBirth;
	private JTextField textAddress;
	private JTextField textPhone;
	private JButton btAdd;
	private JButton btFix;
	private JButton btDelete;
	private JTable table;
	private DefaultTableModel model;
	private Vector vTittle;
	private JTextField textPassWord;
	private JButton bttDelete;
	private JTextField textID;
	private JButton btSearch;

	public EmployeeUI() {
		setBackground(new Color(255, 250, 240));
		setLayout(null);

		lnName = new JLabel("Họ và Tên");
		lnName.setBounds(237, 116, 91, 35);
		lnName.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lnName);

		textName = new JTextField();
		textName.setBounds(323, 118, 165, 35);
		textName.setBackground(new Color(255, 248, 220));
		add(textName);
		textName.setColumns(10);

		lbbirth = new JLabel("Ngày sinh");
		lbbirth.setBounds(670, 116, 91, 35);
		lbbirth.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lbbirth);

		textBirth = new JDateChooser();
		textBirth.setBounds(795, 116, 165, 35);
		textBirth.setBackground(new Color(255, 248, 220));
		add(textBirth);

		lbAddress = new JLabel("Địa chỉ");
		lbAddress.setBounds(237, 174, 83, 35);
		lbAddress.setBackground(new Color(0, 0, 0));
		lbAddress.setFont(new Font("Arial", Font.PLAIN, 15));
		add(lbAddress);

		textAddress = new JTextField();
		textAddress.setBounds(323, 176, 165, 33);
		textAddress.setBackground(new Color(255, 250, 205));
		add(textAddress);
		textAddress.setColumns(10);

		lbPhone = new JLabel("Số điện thoại");
		lbPhone.setBounds(670, 173, 91, 35);
		lbPhone.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lbPhone);

		textPhone = new JTextField();
		textPhone.setBounds(795, 175, 165, 35);
		textPhone.setBackground(new Color(255, 250, 205));
		add(textPhone);
		textPhone.setColumns(10);

		lbSex = new JLabel("Giới tính");
		lbSex.setBounds(237, 236, 81, 35);
		lbSex.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lbSex);

		rdbSex1 = new JRadioButton("Nam ");
		rdbSex1.setBounds(349, 243, 67, 21);
		rdbSex1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(rdbSex1);

		rdbSex2 = new JRadioButton("Nữ");
		rdbSex2.setBounds(443, 243, 48, 21);
		rdbSex2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(rdbSex2);
		// Khởi tạo ButtonGroup và thêm các nút radio vào nhóm
		sexGroup = new ButtonGroup();
		sexGroup.add(rdbSex1);
		sexGroup.add(rdbSex2);

		vTittle = new Vector<>();

		vTittle.add("ID");
		vTittle.add("Họ và Tên");
		vTittle.add("Ngày sinh");
		vTittle.add("Địa chỉ");
		vTittle.add("Số điện thoại");
		vTittle.add("Giới tính");

		table = new JTable();
		table.setBounds(1, 1, 767, 0);
		table.setSelectionBackground(new Color(239, 231, 218));

		add(table);

		Vector vData = new Vector();
		model = new DefaultTableModel(vData, vTittle);

		table.setModel(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(221, 307, 769, 240);
		add(scrollPane);

		btAdd = new JButton("Thêm");
		btAdd.setBounds(221, 583, 112, 50);
		btAdd.setBackground(new Color(255, 255, 255));
		btAdd.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btAdd.setBackground(new Color(176, 199, 173));
		add(btAdd);

		btFix = new JButton("Sửa");
		btFix.setBounds(439, 583, 112, 50);
		btFix.setBackground(new Color(255, 255, 255));

		btFix.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btFix.setBackground(new Color(176, 199, 173));
		add(btFix);

		bttDelete = new JButton("Xóa");
		bttDelete.setBounds(670, 583, 117, 50);
		bttDelete.setBackground(new Color(176, 199, 173));
		bttDelete.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(bttDelete);

		JLabel lnID = new JLabel("Id");
		lnID.setBounds(670, 236, 91, 35);
		lnID.setFont(new Font("Tahoma", Font.PLAIN, 15));
		add(lnID);

		textID = new JTextField();
		textID.setBounds(795, 238, 165, 35);
		textID.setColumns(10);
		textID.setBackground(new Color(255, 248, 220));
		add(textID);

		btSearch = new JButton("Tìm kiếm");
		btSearch.setBounds(876, 583, 117, 50);
		btSearch.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btSearch.setBackground(new Color(176, 199, 173));
		add(btSearch);

	}

	public void setDataModelTable(Vector data) {
		SwingUtilities.invokeLater(() -> {
			model.setDataVector(data, vTittle); // Cập nhật dữ liệu trong bảng
		});
	}

	public JRadioButton getRdbSex1() {
		return rdbSex1;
	}

	public JButton getBtSearch() {
		return btSearch;
	}

	public void setBtSearch(JButton btSearch) {
		this.btSearch = btSearch;
	}

	public void setRdbSex1(JRadioButton rdbSex1) {
		this.rdbSex1 = rdbSex1;
	}

	public JRadioButton getRdbSex2() {
		return rdbSex2;
	}

	public void setRdbSex2(JRadioButton rdbSex2) {
		this.rdbSex2 = rdbSex2;
	}

	public JLabel getLnName() {
		return lnName;
	}

	public void setLnName(JLabel lnName) {
		this.lnName = lnName;
	}

	public JLabel getLbbirth() {
		return lbbirth;
	}

	public void setLbbirth(JLabel birth) {
		this.lbbirth = birth;
	}

	public JLabel getLbAddress() {
		return lbAddress;
	}

	public void setLbAddress(JLabel lbAddress) {
		this.lbAddress = lbAddress;
	}

	public JLabel getLbPhone() {
		return lbPhone;
	}

	public void setLbPhone(JLabel lbPhone) {
		this.lbPhone = lbPhone;
	}

	public JLabel getLbSex() {
		return lbSex;
	}

	public void setLbSex(JLabel lbSex) {
		this.lbSex = lbSex;
	}

	public JTextField getTextName() {
		return textName;
	}

	public void setTextName(JTextField textName) {
		this.textName = textName;
	}

	public JDateChooser getTextbirth() {
		return textBirth;
	}

	public void setTextbirth(JDateChooser textbirth) {
		this.textBirth = textbirth;
	}

	public JTextField getTextAddress() {
		return textAddress;
	}

	public void setTextAddress(JTextField textAddress) {
		this.textAddress = textAddress;
	}

	public JTextField getTextPhone() {
		return textPhone;
	}

	public void setTextPhone(JTextField textPhone) {
		this.textPhone = textPhone;
	}

	public JButton getBtAdd() {
		return btAdd;
	}

	public void setBtAdd(JButton btAdd) {
		this.btAdd = btAdd;
	}

	public JButton getBtFix() {
		return btFix;
	}

	public void setBtFix(JButton btFix) {
		this.btFix = btFix;
	}

	public JButton getBttDelete() {
		return bttDelete;
	}

	public void setBttDelete(JButton bttDelete) {
		this.bttDelete = bttDelete;
	}

	public JTable getTable() {
		return table;
	}

	public void setTable(JTable table) {
		this.table = table;
	}

	public DefaultTableModel getModel() {
		return model;
	}

	public void setModel(DefaultTableModel model) {
		this.model = model;
	}

	public Vector getvTittle() {
		return vTittle;
	}

	public void setvTittle(Vector vTittle) {
		this.vTittle = vTittle;
	}

	public JTextField getTextPassWord() {
		return textPassWord;
	}

	public void setTextPassWord(JTextField textPassWord) {
		this.textPassWord = textPassWord;
	}

	public JTextField getTextID() {
		return textID;
	}

	public void setTextID(JTextField textID) {
		this.textID = textID;
	}

}