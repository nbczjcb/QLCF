package views;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;

public class BodyLayout extends JPanel {

	private static final long serialVersionUID = 1L;


	public BodyLayout() {
		setLayout(null);
		
		JPanel UserWr = new JPanel();
		UserWr.setBackground(new Color(175, 238, 238));
		UserWr.setBounds(96, 220, 271, 221);
		add(UserWr);
		UserWr.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("New label");
		lblNewLabel_3.setFont(new Font("Trebuchet MS", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(23, 140, 105, 42);
		UserWr.add(lblNewLabel_3);
		
		JPanel ProductWr = new JPanel();
		ProductWr.setBackground(new Color(0, 191, 255));
		ProductWr.setBounds(394, 220, 271, 221);
		add(ProductWr);
		ProductWr.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 126, 261, 62);
		ProductWr.add(lblNewLabel_1);
		
		JPanel Calender = new JPanel();
		Calender.setBackground(new Color(0, 0, 255));
		Calender.setBounds(700, 220, 280, 221);
		add(Calender);
		Calender.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setBounds(10, 134, 261, 62);
		Calender.add(lblNewLabel_2);

	}
}
