package library;
import javax.swing.*;
import java.awt.*;

public class GradientPanel extends JPanel {
	public GradientPanel() {
	}

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        // Tạo gradient từ màu xanh dương đến màu vàng
        int w = getWidth();
        int h = getHeight();
        GradientPaint gp = new GradientPaint(0, 0, Color.GREEN , w, h, Color.YELLOW);

        // Vẽ gradient
        g2d.setPaint(gp);
        g2d.fillRect(0, 0, w, h);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        GradientPanel panel = new GradientPanel();
        frame.getContentPane().add(panel);
        frame.getContentPane().setSize(500,500);
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}