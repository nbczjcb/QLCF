import java.sql.Connection;
import java.sql.PreparedStatement;

import org.json.JSONObject;

public class WebhookService {
	public static void handleRequest(String jsonData) {
		try (Connection conn = ConnectSQL.getConnected()) {
			if (conn == null) {
				System.out.println("Không thể kết nối đến cơ sở dữ liệu.");
				return;
			}

			System.out.println("JSON nhận được: " + jsonData); // Thêm log kiểm tra

			JSONObject json = new JSONObject(jsonData);

			if (!json.has("Họ và tên")) {
				System.out.println("Lỗi: Dữ liệu JSON không có trường 'Họ và tên'");
				return;
			}

			String hoVaTen = json.optString("Họ và tên", "");
			String thu2 = json.optString("Thứ 2", "");
			String thu3 = json.optString("Thứ 3", "");
			String thu4 = json.optString("Thứ 4", "");
			String thu5 = json.optString("Thứ 5", "");
			String thu6 = json.optString("Thứ 6", "");
			String thu7 = json.optString("Thứ 7", "");
			String chuNhat = json.optString("Chủ nhật", "");

			if (hoVaTen.isEmpty()) {
				System.out.println("Lỗi: 'Họ và tên' bị trống.");
				return;
			}

			String query = "INSERT INTO lichlam ([Họ và tên], [Thứ 2], [Thứ 3], [Thứ 4], [Thứ 5], [Thứ 6], [Thứ 7], [Chủ nhật]) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

			try (PreparedStatement stmt = conn.prepareStatement(query)) {
				stmt.setString(1, hoVaTen);
				stmt.setString(2, thu2);
				stmt.setString(3, thu3);
				stmt.setString(4, thu4);
				stmt.setString(5, thu5);
				stmt.setString(6, thu6);
				stmt.setString(7, thu7);
				stmt.setString(8, chuNhat);

				stmt.executeUpdate();
				System.out.println("Dữ liệu đã được cập nhật vào bảng lịch làm.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Lỗi khi xử lý Webhook.");
		}
	}
}
