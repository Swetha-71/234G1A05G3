import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class App {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api/v1/optimize", new MaintenanceHandler());
        server.setExecutor(null);
        System.out.println("Backend running smoothly at http://localhost:8080/api/v1/optimize");
        server.start();
    }
}