package views;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

public class BarChartExample extends JPanel {

	private static final Dimension CHART_PANEL_SIZE = new Dimension(800, 600);
	private static final double ITEM_MARGIN = 0.2;

	private JFreeChart chart;
	private ChartPanel chartPanel;
	private CategoryPlot plot;
	private DefaultCategoryDataset barDataset;
	private DefaultPieDataset pieDataset;
	private BarRenderer renderer;
	private NumberAxis rangeAxis;
	private JPanel panel;
	private JTable table;
	private JScrollPane scrollPane;
	private DefaultTableModel tableModel;
	private JButton updateButton;
	private JButton switchChartButton;

	public BarChartExample() {
		Dataset();
		Chart();
		ChartPanel();
		TablePanel();
		setLayout(new BorderLayout());
		add(chartPanel, BorderLayout.CENTER);
		add(panel, BorderLayout.EAST);
	}

	private void Dataset() {
		barDataset = new DefaultCategoryDataset();
		pieDataset = new DefaultPieDataset();
	}

	private void Chart() {
		chart = ChartFactory.createBarChart("Biểu Đồ Doanh Thu", "Ngày", "Doanh Thu", barDataset,
				PlotOrientation.VERTICAL, true, true, false);
		plot = chart.getCategoryPlot();
		renderer = (BarRenderer) plot.getRenderer();
		renderer.setSeriesPaint(0, new Color(30, 144, 255)); // Màu xanh dương đậm
		renderer.setItemMargin(ITEM_MARGIN);
		rangeAxis = (NumberAxis) plot.getRangeAxis();
		rangeAxis.setNumberFormatOverride(new java.text.DecimalFormat("###,### VNĐ"));
	}

	private void ChartPanel() {
		chartPanel = new ChartPanel(chart);
		chartPanel.setPreferredSize(CHART_PANEL_SIZE);
		chartPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	}

	private void TablePanel() {
		panel = new JPanel(new BorderLayout());
		panel.setBorder(new EmptyBorder(10, 10, 10, 10));

		tableModel = new DefaultTableModel(new String[] { "Ngày", "Doanh Thu" }, 0);
		table = new JTable(tableModel);
		table.setFont(new Font("SansSerif", Font.PLAIN, 14));
		table.setRowHeight(30);
		table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

		scrollPane = new JScrollPane(table);
		scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		panel.add(scrollPane, BorderLayout.CENTER);

		UpdateButton();
		SwitchChartButton();

		JPanel buttonPanel = new JPanel(new BorderLayout());
		buttonPanel.add(switchChartButton, BorderLayout.NORTH);
		buttonPanel.add(updateButton, BorderLayout.SOUTH);
		panel.add(buttonPanel, BorderLayout.SOUTH);
	}

	private void UpdateButton() {
		updateButton = new JButton("Cập nhật doanh thu");
		updateButton.setForeground(Color.WHITE);
		updateButton.setBackground(new Color(46, 204, 113));
		updateButton.setFont(new Font("SansSerif", Font.BOLD, 14));
		updateButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
		updateButton.setPreferredSize(new Dimension(180, 50));
	}

	private void SwitchChartButton() {
		switchChartButton = new JButton("Chuyển đổi biểu đồ");
		switchChartButton.setForeground(Color.WHITE);
		switchChartButton.setBackground(new Color(231, 76, 60));
		switchChartButton.setFont(new Font("SansSerif", Font.BOLD, 14));
		switchChartButton.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
		switchChartButton.setPreferredSize(new Dimension(180, 50));
	}

	public void switchToPieChart() {
		chart = ChartFactory.createPieChart("Tỷ Lệ Doanh Thu Theo Món", pieDataset, true, true, false);
		PiePlot plot = (PiePlot) chart.getPlot();
		plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: ({2})"));
		plot.setLabelFont(new Font("SansSerif", Font.PLAIN, 15));
		plot.setSimpleLabels(true);
		chartPanel.setChart(chart);
	}

	public void switchToBarChart() {
		chart = ChartFactory.createBarChart("Biểu Đồ Doanh Thu", "Ngày", "Doanh Thu", barDataset,
				PlotOrientation.VERTICAL, true, true, false);
		chartPanel.setChart(chart);
	}

	public void updateTableColumns(String[] columnNames) {
		tableModel.setColumnIdentifiers(columnNames);
	}

	public JButton getUpdateButton() {
		return updateButton;
	}

	public JButton getSwitchChartButton() {
		return switchChartButton;
	}

	public DefaultTableModel getTableModel() {
		return tableModel;
	}

	public DefaultCategoryDataset getBarDataset() {
		return barDataset;
	}

	public DefaultPieDataset getPieDataset() {
		return pieDataset;
	}
}
