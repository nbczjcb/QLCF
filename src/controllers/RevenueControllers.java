package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import models.Revenue;
import models.revenueFood;
import views.BarChartExample;

public class RevenueControllers {
	private BarChartExample revenueViews;
	private Revenue revenue;
	private revenueFood revenueFood;
	private boolean isBarChart = true;

	public RevenueControllers(Revenue rv, revenueFood rf, BarChartExample chart) {
		revenue = rv;
		revenueFood = rf;
		revenueViews = chart;

		// Hiển thị dữ liệu doanh thu theo ngày ban đầu
		revenue.getAll(revenueViews.getBarDataset(), revenueViews.getTableModel());

		// Sự kiện cập nhật dữ liệu
		revenueViews.getUpdateButton().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (isBarChart) {
					revenue.getAll(revenueViews.getBarDataset(), revenueViews.getTableModel());
				} else {
					revenueFood.getAll(revenueViews.getPieDataset(), revenueViews.getTableModel());
				}
			}
		});

		// Sự kiện chuyển đổi giữa biểu đồ cột và biểu đồ tròn
		revenueViews.getSwitchChartButton().addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (isBarChart) {
					// Chuyển sang biểu đồ tròn và cập nhật bảng dữ liệu theo món ăn
					revenueFood.getAll(revenueViews.getPieDataset(), revenueViews.getTableModel());
					revenueViews.switchToPieChart();
					revenueViews.updateTableColumns(new String[] { "Tên Món", "Doanh Thu" });
				} else {
					// Chuyển sang biểu đồ cột và cập nhật bảng dữ liệu theo ngày
					revenue.getAll(revenueViews.getBarDataset(), revenueViews.getTableModel());
					revenueViews.switchToBarChart();
					revenueViews.updateTableColumns(new String[] { "Ngày", "Doanh Thu" });
				}
				isBarChart = !isBarChart;
			}
		});
	}

	public BarChartExample getRevenueViews() {
		return revenueViews;
	}

	public void setRevenueViews(BarChartExample revenueViews) {
		this.revenueViews = revenueViews;
	}

	public Revenue getRevenue() {
		return revenue;
	}

	public void setRevenue(Revenue revenue) {
		this.revenue = revenue;
	}

	public revenueFood getRevenueFood() {
		return revenueFood;
	}

	public void setRevenueFood(revenueFood revenueFood) {
		this.revenueFood = revenueFood;
	}

	public boolean isBarChart() {
		return isBarChart;
	}

	public void setBarChart(boolean isBarChart) {
		this.isBarChart = isBarChart;
	}
}
