package services;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.Scanner;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public class SimpleWebhookServer {
	public static void main(String[] args) throws IOException {
		int port = 8080;
		HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

		server.createContext("/webhook", new WebhookHandler());
		server.setExecutor(null);
		server.start();

		System.out.println("Server đang chạy trên cổng " + port);
		System.out.println("Chạy lệnh sau trong terminal để lấy URL công khai:");
		System.out.println("ngrok http " + port);
	}

	static class WebhookHandler implements HttpHandler {
		@Override
		public void handle(HttpExchange exchange) throws IOException {
			if ("POST".equals(exchange.getRequestMethod())) {
				Scanner scanner = new Scanner(exchange.getRequestBody()).useDelimiter("\\A");
				String requestBody = scanner.hasNext() ? scanner.next() : "";
				scanner.close();

				System.out.println("Dữ liệu nhận được từ Google Form:");
				System.out.println(requestBody);

				String response = "Dữ liệu nhận thành công!";
				exchange.sendResponseHeaders(200, response.length());
				OutputStream os = exchange.getResponseBody();
				os.write(response.getBytes());
				os.close();
			}
		}
	}
}
