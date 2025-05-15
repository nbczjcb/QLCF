package services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectSQL {

	private Connection conn = null;
	private static ConnectSQL instance = null;

	// Constructor private để không thể tạo trực tiếp đối tượng này từ ngoài
	private ConnectSQL() {
		try {
			String userName = "sa"; // Tên đăng nhập SQL Server
			String password = "123456"; // Mật khẩu
			String DatabaseName = "qlcf"; // Tên cơ sở dữ liệu
			String url = "jdbc:sqlserver://localhost:1433;databaseName=" + DatabaseName + ";encrypt=true"
					+ ";trustservercertificate=true"; // URL kết nối

			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); // Driver SQL Server
			this.conn = DriverManager.getConnection(url, userName, password); // Kết nối
			System.out.println("Đã kết nối tới SQL Server");
		} catch (Exception e) {
			e.printStackTrace(); // In lỗi nếu xảy ra
		}
	}

	// Phương thức lấy instance (Singleton Pattern)
	public static ConnectSQL getInstance() {
		if (instance == null) {
			instance = new ConnectSQL();
		}
		return instance;
	}

	// Phương thức kiểm tra và lấy kết nối
	public static Connection getConnected() {
		instance = getInstance();
		if (instance.conn == null || isConnectionClosed(instance.conn)) {
			// Nếu kết nối đã bị đóng hoặc chưa được khởi tạo, tạo lại kết nối
			instance = new ConnectSQL();
		}
		return instance.getConn();
	}

	// Phương thức kiểm tra trạng thái của kết nối
	private static boolean isConnectionClosed(Connection conn) {
		try {
			return conn == null || conn.isClosed();
		} catch (SQLException e) {
			e.printStackTrace();
			return true;
		}
	}

	// Lấy kết nối từ instance
	public Connection getConn() {
		return conn;
	}
}
