// triển khai sql theo singleton
package services;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectMySQL {

	private Connection conn = null;
	private static ConnectMySQL instance = null;

	private ConnectMySQL() {
		try {
			String userName = "root";
			String password = "";
			String DatabaseName = "qlicoffee";
			String url = "jdbc:mysql://localhost:3306/" + DatabaseName;
			Class.forName("com.mysql.cj.jdbc.Driver");
			this.conn = DriverManager.getConnection(url, userName, password);
			System.out.println("Đã kết nối tới SQL");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static ConnectMySQL getInstance() {
		if (instance == null) {
			instance = new ConnectMySQL();
		}
		return instance;
	}

	public static Connection getConnected() {
		instance = getInstance();
		return instance.getConn();
	}

	public Connection getConn() {
		return conn;
	}
}
