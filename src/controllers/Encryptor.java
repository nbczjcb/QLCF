package controllers;

public class Encryptor {
	public String xorEncrypt(String input) {
		String key = "1123";
		StringBuilder output = new StringBuilder();
		for (int i = 0; i < input.length(); i++) {
			char c = (char) (input.charAt(i) ^ key.charAt(i % key.length()));
			output.append(c);
		}
		return output.toString();
	}

	public String xorDecrypt(String encrypted) {
		return xorEncrypt(encrypted);
	}
}
