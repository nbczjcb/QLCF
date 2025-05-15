package services;
import java.sql.Connection;
public class ConnectSQLMain {
public static void main(String[] args) {
	Connection conn = ConnectSQL.getConnected(); 
}
}
