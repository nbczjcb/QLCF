package CustomComponents;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CustomButton extends JButton {
    private Color normalColor = Color.WHITE;
    private Color hoverColor = Color.GREEN;
    private Color pressedColor= Color.WHITE;
    private Color textColor;

    public CustomButton(String text) {
    	
        super(text);
        initDefaults();
    }

    public CustomButton(String text, Color normalColor, Color hoverColor, Color pressedColor, Color textColor) {
        super(text);
        this.normalColor = normalColor;
        this.hoverColor = hoverColor;
        this.pressedColor = pressedColor;
        this.textColor = textColor;

        initDefaults();
        applyColors();
    }

    private void initDefaults() {
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(true);
        setBorderPainted(false); // Loại bỏ border
        setFont(new Font("Arial", Font.PLAIN, 14)); // Thiết lập font mặc định
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(normalColor);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(pressedColor);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(hoverColor);
            }
        });
    }

    private void applyColors() {
        setBackground(normalColor);
        setForeground(textColor);
    }

    // Phương thức setter để thiết lập màu sắc
    public void setNormalColor(Color normalColor) {
        this.normalColor = normalColor;
        setBackground(normalColor);
    }

    public void setHoverColor(Color hoverColor) {
        this.hoverColor = hoverColor;
    }

    public void setPressedColor(Color pressedColor) {
        this.pressedColor = pressedColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
        setForeground(textColor);
    }

    // Phương thức thiết lập kích thước nút
    public void setButtonSize(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
    }

    // Phương thức thiết lập màu sắc nhanh
    public void setColors(Color normal, Color hover, Color pressed, Color text) {
        this.normalColor = normal;
        this.hoverColor = hover;
        this.pressedColor = pressed;
        this.textColor = text;
        applyColors();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
