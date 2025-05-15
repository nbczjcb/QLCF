
package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.table.DefaultTableModel;

import org.jfree.data.category.DefaultCategoryDataset;

import services.ConnectSQL;

public class Revenue {

	private static final int DAYS_RANGE = 6;
	private static final Logger LOGGER = Logger.getLogger(Revenue.class.getName());

	private int id;
	private String date;
	private double totalRevenue;

	public Revenue() {
		this.id = 0;
		this.date = "";
		this.totalRevenue = 0;
	}

	public Revenue(int id, String date, double totalRevenue) {
		this.id = id;
		this.date = date;
		this.totalRevenue = totalRevenue;
	}

	public HashMap<String, Double> getAll(DefaultCategoryDataset dataset, DefaultTableModel tableModel) {
		HashMap<String, Double> revenues = new HashMap<>();
		LocalDate today = LocalDate.now();
		LocalDate startDate = today.minusDays(DAYS_RANGE);

		String query = "SELECT date, SUM(totalrevenue) AS totalrevenue FROM revenue WHERE date >= ? GROUP BY date ORDER BY date ASC";

		try (Connection conn = ConnectSQL.getConnected(); PreparedStatement pstmt = conn.prepareStatement(query)) {

			revenues.clear();
			tableModel.setRowCount(0);
			dataset.clear();

			pstmt.setString(1, startDate.toString());
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					String date = rs.getString("date");
					double totalRevenue = rs.getDouble("totalrevenue");

					revenues.put(date, totalRevenue);
					tableModel.addRow(new Object[] { date, totalRevenue });
				}
			}

			for (int i = DAYS_RANGE; i >= 0; i--) {
				LocalDate date = today.minusDays(i);
				String formattedDate = date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
				double amount = revenues.getOrDefault(formattedDate, 0.0);
				dataset.addValue(amount, "Doanh Thu", formattedDate);
			}

		} catch (SQLException e) {
			LOGGER.log(Level.SEVERE, "Database error", e);
		}

		return revenues;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

}
