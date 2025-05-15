package services;
import java.sql.Connection;

public class ConnectMySQLMain {
public static void main(String[] args) {
	Connection conn = ConnectMySQL.getConnected(); 
}

}
