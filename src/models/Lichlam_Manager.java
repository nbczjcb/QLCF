package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import services.ConnectSQL;

public class Lichlam_Manager {

    private Connection conn;

    public Lichlam_Manager() {
        conn = ConnectSQL.getConnected();
    }

    public void updateLichLam(String shift, String day, String newSchedule) throws SQLException {
        String sql = "UPDATE lichlam SET " + day + " = ? WHERE shift = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newSchedule);
            stmt.setString(2, shift);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new SQLException("Lỗi khi cập nhật lịch làm vào cơ sở dữ liệu.");
        }
    }

    public List<String[]> getLichLamData() {
        List<String[]> lichLamData = new ArrayList<>();
        String query = "SELECT * FROM lichlam";

        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                String[] row = new String[8];
                row[0] = rs.getString("buổi");
                row[1] = rs.getString("thứ 2");
                row[2] = rs.getString("thứ 3");
                row[3] = rs.getString("thứ 4");
                row[4] = rs.getString("thứ 5");
                row[5] = rs.getString("thứ 6");
                row[6] = rs.getString("thứ 7");
                row[7] = rs.getString("chủ nhật");
                lichLamData.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lichLamData;
    }
}
