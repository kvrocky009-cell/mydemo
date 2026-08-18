import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {

    public static void main(String[] args) throws IOException {
        int port = 8080;

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", exchange -> {
            String response = "Hello! This app was deployed via Jenkins CI/CD pipeline.";
            sendResponse(exchange, response);
        });

        server.createContext("/health", exchange -> {
            String response = "OK";
            sendResponse(exchange, response);
        });

        server.createContext("/version", exchange -> {
            String response = "App Version: 1.0.0";
            sendResponse(exchange, response);
        });

        server.setExecutor(null);
        server.start();

        System.out.println("Server started on port " + port);
    }

    private static void sendResponse(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
