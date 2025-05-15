package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.table.DefaultTableModel;

import org.jfree.data.general.DefaultPieDataset;

import services.ConnectSQL;

public class revenueFood {

	private static final Logger LOGGER = Logger.getLogger(revenueFood.class.getName());

	private int id;
	private String nameFood;
	private double revenue;

	public revenueFood() {
		this.id = 0;
		this.nameFood = "";
		this.revenue = 0.0;
	}

	public revenueFood(int id, String nameFood, double revenue) {
		this.id = id;
		this.nameFood = nameFood;
		this.revenue = revenue;
	}

	public HashMap<String, Double> getAll(DefaultPieDataset dataset, DefaultTableModel tableModel) {
		HashMap<String, Double> revenues = new HashMap<>();
		double totalRevenue = 0.0;

		String query = "SELECT nameFood, SUM(revenue) AS revenue FROM revenueFood GROUP BY nameFood";

		try (Connection conn = ConnectSQL.getConnected(); PreparedStatement pstmt = conn.prepareStatement(query)) {

			revenues.clear();
			if (tableModel != null) {
				tableModel.setRowCount(0);
			}
			dataset.clear();

			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					String nameFood = rs.getString("nameFood");
					double revenue = rs.getDouble("revenue");
					revenues.put(nameFood, revenue);
					totalRevenue += revenue;

					if (tableModel != null) {
						tableModel.addRow(new Object[] { nameFood, revenue });
					}
				}
			}

			for (String nameFood : revenues.keySet()) {
				double percentage = (revenues.get(nameFood) / totalRevenue) * 100;
				dataset.setValue(nameFood, percentage);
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

	public String getNameFood() {
		return nameFood;
	}

	public void setNameFood(String nameFood) {
		this.nameFood = nameFood;
	}

	public double getRevenue() {
		return revenue;
	}

	public void setRevenue(double revenue) {
		this.revenue = revenue;
	}
}