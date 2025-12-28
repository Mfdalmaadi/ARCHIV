package api;

import com.sun.net.httpserver.*;
import service.AdminService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class AdminBookHandler implements HttpHandler {

    private AdminService service = new AdminService();

    @Override
    public void handle(HttpExchange ex) throws IOException {

        if (Cors.handle(ex)) return;

        String body = new String(
                ex.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );
        String[] params = body.split("&");

        try {
            // ADD BOOK
            if (ex.getRequestMethod().equalsIgnoreCase("POST")) {

                String title = params[0].split("=")[1];
                String author = params[1].split("=")[1];
                int qty = Integer.parseInt(params[2].split("=")[1]);

                service.addBook(title, author, qty);
                respond(ex, "OK");
            }

            // UPDATE BOOK
            else if (ex.getRequestMethod().equalsIgnoreCase("PUT")) {

                Long id = Long.parseLong(params[0].split("=")[1]);
                String title = params[1].split("=")[1];
                String author = params[2].split("=")[1];
                int qty = Integer.parseInt(params[3].split("=")[1]);

                service.updateBook(id, title, author, qty);
                respond(ex, "OK");
            }

            // DELETE BOOK
            else if (ex.getRequestMethod().equalsIgnoreCase("DELETE")) {

                Long id = Long.parseLong(params[0].split("=")[1]);
                service.deleteBook(id);
                respond(ex, "OK");
            }

            else {
                ex.sendResponseHeaders(405, -1);
            }

        } catch (Exception e) {
            e.printStackTrace();
            respond(ex, "ERROR");
        }
    }

    private void respond(HttpExchange ex, String msg) throws IOException {
        ex.sendResponseHeaders(200, msg.length());
        ex.getResponseBody().write(msg.getBytes());
        ex.close();
    }
}
