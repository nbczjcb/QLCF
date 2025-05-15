package views;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import controllers.ProductControllers;
import models.Product;

public class ProductUI extends JPanel {
	private JTextField TF_id;
	private JTextField TF_name;
	private JTextField TF_id_type;
	private JTextField TF_name_type;
	private JTextField TF_price;
	private JButton btnAdd;
	private JButton btnUpdate;
	private JButton btnDelete;
	private JTable table;
	private JScrollPane scrollPane;
	private DefaultTableModel tableModel;
	private Vector title_table;
	private JButton btnAdd_type;
	private JButton btnUpdate_type;
	private JButton btnDelete_type;
	private JButton btnSearch;
	private JLabel lbl_picture;
	private JButton btnReset;

	public JLabel getLbl_picture() {
		return lbl_picture;
	}

	public void setLbl_picture(JLabel lbl_picture) {
		this.lbl_picture = lbl_picture;
	}

	private ProductControllers productControllers;

	public ProductUI() {

		setLayout(null);
		setVisible(true);
		JPanel panelInfo = new JPanel();// panel chứa thông tin sản phẩm
		panelInfo.setBackground(new Color(255, 250, 240));
		panelInfo.setBounds(0, 0, 480, 387);
		add(panelInfo);
		panelInfo.setLayout(null);

		JLabel lb_info = new JLabel("INFOMATION");
		lb_info.setHorizontalAlignment(SwingConstants.CENTER);
		lb_info.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lb_info.setBounds(135, 10, 201, 32);
		panelInfo.add(lb_info);

		JLabel lb_id = new JLabel("ID");
		lb_id.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lb_id.setBounds(108, 79, 16, 26);
		panelInfo.add(lb_id);

		TF_id = new JTextField();// thanh nhập/hiển thị id sản phẩm
		TF_id.setBackground(new Color(255, 250, 205));
		TF_id.setFont(new Font("Tahoma", Font.PLAIN, 15));
		TF_id.setBounds(179, 79, 136, 32);
		panelInfo.add(TF_id);
		TF_id.setColumns(10);

		JLabel lb_name = new JLabel("Tên sản phẩm");
		lb_name.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lb_name.setBounds(72, 129, 97, 26);
		panelInfo.add(lb_name);

		TF_name = new JTextField();// thanh nhập/hiển thị tên sản phẩm
		TF_name.setBackground(new Color(255, 250, 205));
		TF_name.setFont(new Font("Tahoma", Font.PLAIN, 15));
		TF_name.setColumns(10);
		TF_name.setBounds(179, 127, 215, 32);
		panelInfo.add(TF_name);

		JLabel lb_id_type = new JLabel("Mã phân loại");
		lb_id_type.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lb_id_type.setBounds(72, 182, 97, 26);
		panelInfo.add(lb_id_type);

		TF_id_type = new JTextField();// thanh nhập/hiển thị mã phân loại(type_id)
		TF_id_type.setBackground(new Color(255, 250, 205));
		TF_id_type.setFont(new Font("Tahoma", Font.PLAIN, 15));
		TF_id_type.setColumns(10);
		TF_id_type.setBounds(179, 180, 109, 32);
		panelInfo.add(TF_id_type);

		JLabel lb_name_type = new JLabel("Tên phân loại");
		lb_name_type.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lb_name_type.setBounds(72, 233, 97, 26);
		panelInfo.add(lb_name_type);

		TF_name_type = new JTextField();// thanh nhập/hiển thị tên phân loại(type_name)
		TF_name_type.setBackground(new Color(255, 250, 205));
		TF_name_type.setFont(new Font("Tahoma", Font.PLAIN, 15));
		TF_name_type.setColumns(10);
		TF_name_type.setBounds(180, 231, 215, 32);
		panelInfo.add(TF_name_type);

		JLabel lb_price = new JLabel("Giá");
		lb_price.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lb_price.setBounds(108, 286, 30, 26);
		panelInfo.add(lb_price);

		TF_price = new JTextField();// thanh nhập/hiển thị giá
		TF_price.setBackground(new Color(255, 250, 205));
		TF_price.setFont(new Font("Tahoma", Font.PLAIN, 15));
		TF_price.setColumns(10);
		TF_price.setBounds(179, 286, 174, 32);
		panelInfo.add(TF_price);

		JPanel panelButton = new JPanel();
		panelButton.setBounds(0, 390, 480, 362);
		add(panelButton);
		panelButton.setBackground(new Color(255, 250, 240));
		panelButton.setLayout(null);

		btnAdd = new JButton("New button");
		btnAdd.setBackground(new Color(60, 179, 113));
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnAdd.setText("Thêm");
		btnAdd.setBounds(65, 43, 131, 47);
		btnAdd.setBackground(new Color(176, 199, 173));

		panelButton.add(btnAdd);

		btnUpdate = new JButton("New button");
		btnUpdate.setText("Sửa ");
		btnUpdate.setBounds(252, 43, 142, 47);
		btnUpdate.setBackground(new Color(176, 199, 173));
		panelButton.add(btnUpdate);

		btnDelete = new JButton("New button");
		btnDelete.setText("Xóa");
		btnDelete.setBounds(65, 120, 131, 47);
		btnDelete.setBackground(new Color(176, 199, 173));
		panelButton.add(btnDelete);

		btnAdd_type = new JButton("Thêm mã P.loại");
		btnAdd_type.setBounds(252, 120, 142, 47);
		btnAdd_type.setBackground(new Color(176, 199, 173));
		panelButton.add(btnAdd_type);

		btnUpdate_type = new JButton("Sửa mã P.loại");
		btnUpdate_type.setBounds(65, 191, 131, 47);
		btnUpdate_type.setBackground(new Color(176, 199, 173));
		panelButton.add(btnUpdate_type);

		btnDelete_type = new JButton("Xóa mã P.loại");
		btnDelete_type.setBounds(252, 191, 142, 47);
		btnDelete_type.setBackground(new Color(176, 199, 173));
		panelButton.add(btnDelete_type);

		btnSearch = new JButton("tìm kiếm");
		btnSearch.setBackground(new Color(176, 199, 173));
		btnSearch.setBounds(65, 263, 131, 47);
		panelButton.add(btnSearch);

		btnReset = new JButton("Reset");
		btnReset.setBounds(252, 263, 142, 47);
		btnReset.setBackground(new Color(176, 199, 173));
		panelButton.add(btnReset);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(480, 0, 724, 752);

		add(scrollPane);

		table = new JTable();
		table.setFont(new Font("Arial", Font.PLAIN, 15));
		scrollPane.setViewportView(table);

		title_table = new Vector();
		title_table.add("ID");
		title_table.add("Tên");
		title_table.add("Giá");
		title_table.add("Mã Phân Loại");
		title_table.add("Tên phân loại");

		Vector data_table = new Vector();
		tableModel = new DefaultTableModel(data_table, title_table);
		table.setModel(tableModel);

	}

	public JTextField getTF_id() {
		return TF_id;
	}

	public void setTF_id(JTextField tF_id) {
		TF_id = tF_id;
	}

	public JTextField getTF_name() {
		return TF_name;
	}

	public void setTF_name(JTextField tF_name) {
		TF_name = tF_name;
	}

	public JTextField getTF_id_type() {
		return TF_id_type;
	}

	public void setTF_id_type(JTextField tF_id_type) {
		TF_id_type = tF_id_type;
	}

	public JTextField getTF_name_type() {
		return TF_name_type;
	}

	public void setTF_name_type(JTextField tF_name_type) {
		TF_name_type = tF_name_type;
	}

	public JTextField getTF_price() {
		return TF_price;
	}

	public void setTF_price(JTextField tF_price) {
		TF_price = tF_price;
	}

	public JTable getTable() {
		return table;
	}

	public void setTable(JTable table) {
		this.table = table;
	}

	public JButton getBtnAdd() {
		return btnAdd;
	}

	public void setBtnAdd(JButton btnAdd) {
		this.btnAdd = btnAdd;
	}

	public JButton getBtnUpdate() {
		return btnUpdate;
	}

	public void setBtnUpdate(JButton btnUpdate) {
		this.btnUpdate = btnUpdate;
	}

	public JButton getBtnDelete() {
		return btnDelete;
	}

	public void setBtnDelete(JButton btnDelete) {
		this.btnDelete = btnDelete;
	}

	public AbstractButton getBtnReset() {
		return btnReset;
	}

	public void setBtnReset(JButton btnReset) {
		this.btnReset = btnReset;
	}

	public JScrollPane getScrollPane() {
		return scrollPane;
	}

	public void setScrollPane(JScrollPane scrollPane) {
		this.scrollPane = scrollPane;
	}

	public DefaultTableModel getTableModel() {
		return tableModel;
	}

	public void setTableModel(DefaultTableModel tableModel) {
		this.tableModel = tableModel;
	}

	public Vector getTitle_table() {
		return title_table;
	}

	public void setTitle_table(Vector title_table) {
		this.title_table = title_table;
	}

	public void setDataModelTable(Vector data_table) {
		tableModel.setDataVector(data_table, title_table);
	}

	public JButton getBtnAdd_type() {
		return btnAdd_type;
	}

	public void setBtnAdd_type(JButton btnAdd_type) {
		this.btnAdd_type = btnAdd_type;
	}

	public JButton getBtnUpdate_type() {
		return btnUpdate_type;
	}

	public void setBtnUpdate_type(JButton btnUpdate_type) {
		this.btnUpdate_type = btnUpdate_type;
	}

	public JButton getBtnDelete_type() {
		return btnDelete_type;
	}

	public void setBtnDelete_type(JButton btnDelete_type) {
		this.btnDelete_type = btnDelete_type;
	}

	public JButton getBtnSearch() {
		return btnSearch;
	}

	public void setBtnSearch(JButton btnSearch) {
		this.btnSearch = btnSearch;
	}

	public void clearData() {
		TF_id.setText("");
		TF_name.setText("");
		TF_id_type.setText("");
		TF_name_type.setText("");
		TF_price.setText("");

	}

	public void loadData(Product p) {
		TF_id.setText(Integer.toString(p.getProduct_id()));
		TF_name_type.setText(p.getProduct_name());
		TF_id_type.setText(Integer.toString(p.getProduct_type_id()));
		TF_name_type.setText(p.getProduct_type_name());
		TF_price.setText(Float.toString(p.getProduct_price()));

	}

}
