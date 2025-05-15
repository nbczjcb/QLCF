package library;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashedPassword {

	
	 public HashedPassword() {
		super();
	}

	public static String hashPasswordSHA256(String password) {
	        try {
	            // Tạo MessageDigest cho SHA-256
	            MessageDigest digest = MessageDigest.getInstance("SHA-256");
	            byte[] hash = digest.digest(password.getBytes());

	            // Chuyển đổi byte[] thành chuỗi hex
	            StringBuilder hexString = new StringBuilder();
	            for (byte b : hash) {
	                String hex = Integer.toHexString(0xff & b);
	                if (hex.length() == 1) hexString.append('0');
	                hexString.append(hex);
	            }
	            return hexString.toString();
	        } catch (NoSuchAlgorithmException e) {
	            throw new RuntimeException("Error: SHA-256 algorithm not found.");
	        }
	 }
	
}
