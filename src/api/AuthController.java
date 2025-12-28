package api;

import com.sun.net.httpserver.*;
import service.AuthService;
import model.User;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class AuthController implements HttpHandler {

    private AuthService auth = new AuthService();

    @Override
    public void handle(HttpExchange ex) throws IOException {

        String body = new String(
                ex.getRequestBody().readAllBytes(),
                StandardCharsets.UTF_8
        );
        String[] params = body.split("&");

        try {
            if (ex.getRequestMethod().equalsIgnoreCase("POST")) {

                String email = params[0].split("=")[1];
                String password = params[1].split("=")[1];

                // LOGIN
                if (ex.getRequestURI().getPath().endsWith("/login")) {

                    User user = auth.login(email, password);

                    if (user != null) {
                        respond(ex, "OK");
                    } else {
                        respond(ex, "FAIL");
                    }
                }

                // REGISTER
                if (ex.getRequestURI().getPath().endsWith("/register")) {
                    auth.registerClient(email, password);
                    respond(ex, "OK");
                }
            } else {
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
