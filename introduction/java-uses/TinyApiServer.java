import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * "Web applications and APIs" from the tutorial, with nothing but the JDK:
 * a tiny HTTP server that returns JSON. Spring Boot does the same thing at scale.
 *
 * Run it, then open http://localhost:8080/api/hello in a browser.
 * Pass "--once" to answer a single request and stop (used by the automated build).
 *
 * Tutorial: https://tech-learn.dev/java/introduction/java-uses
 */
public class TinyApiServer {

    public static void main(String[] args) throws IOException, InterruptedException {
        boolean once = args.length > 0 && args[0].equals("--once");
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/hello", exchange -> {
            String name = "world";
            String query = exchange.getRequestURI().getQuery();      // e.g. name=Ajeet
            if (query != null && query.startsWith("name=")) {
                name = query.substring(5);
            }
            byte[] body = ("{\"message\": \"Hello, " + name + "!\"}").getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream out = exchange.getResponseBody()) {
                out.write(body);
            }
        });

        server.start();
        System.out.println("Listening on http://localhost:8080/api/hello  (Ctrl+C to stop)");

        if (once) {                                    // self-test: call our own API, then stop
            var client = java.net.http.HttpClient.newHttpClient();
            var request = java.net.http.HttpRequest.newBuilder(
                    java.net.URI.create("http://localhost:8080/api/hello?name=TechLearn")).build();
            String response = client.send(request,
                    java.net.http.HttpResponse.BodyHandlers.ofString()).body();
            System.out.println("Response: " + response);
            server.stop(0);
        }
    }
}
