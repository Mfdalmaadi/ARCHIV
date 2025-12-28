package api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import service.EmpruntService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class BorrowHandler implements HttpHandler {

    private EmpruntService service = new EmpruntService();

    @Override
    public void handle(HttpExchange ex) throws IOException {

        if (Cors.handle(ex)) return;

        // غير POST مسموح
        if (!ex.getRequestMethod().equalsIgnoreCase("POST")) {
            ex.sendResponseHeaders(405, -1);
            return;
        }

        try {
            // body: userId=1&bookId=2
            String body = new String(
                    ex.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            String[] params = body.split("&");
            Long userId = Long.parseLong(params[0].split("=")[1]);
            Long bookId = Long.parseLong(params[1].split("=")[1]);

            service.borrow(userId, bookId);

            respond(ex, "OK");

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
