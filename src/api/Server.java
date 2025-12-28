package api;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpContext;
import java.net.InetSocketAddress;

public class Server {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);

        HttpContext authLogin = server.createContext("/auth/login", new AuthController());
        HttpContext authRegister = server.createContext("/auth/register", new AuthController());
        HttpContext books = server.createContext("/books", new BookHandler());
        HttpContext borrow = server.createContext("/borrow", new BorrowHandler());
        HttpContext emprunts = server.createContext("/emprunts", new EmpruntHandler());
        HttpContext adminBooks = server.createContext("/admin/books", new AdminBookHandler());
        HttpContext adminUsers = server.createContext("/admin/users", new AdminUserHandler());

        authLogin.getFilters().add(new CorsFilter());
        authRegister.getFilters().add(new CorsFilter());
        books.getFilters().add(new CorsFilter());
        borrow.getFilters().add(new CorsFilter());
        emprunts.getFilters().add(new CorsFilter());
        adminBooks.getFilters().add(new CorsFilter());
        adminUsers.getFilters().add(new CorsFilter());

        server.start();
        System.out.println("API running on http://localhost:8081");
    }
}
