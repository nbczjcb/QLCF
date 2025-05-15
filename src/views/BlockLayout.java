package views;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;

public class BlockLayout extends JPanel {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public BlockLayout() {

		setBounds(100, 100, 859, 666);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Bạn không có chức năng này");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 28));
		lblNewLabel.setForeground(new Color(255, 0, 0));
		lblNewLabel.setBounds(47, 118, 519, 163);
		contentPane.add(lblNewLabel);
	}
}
