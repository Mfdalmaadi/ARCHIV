package api;

import com.sun.net.httpserver.*;
import service.AdminService;
import model.User;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class AdminUserHandler implements HttpHandler {

    private AdminService service = new AdminService();

    @Override
    public void handle(HttpExchange ex) throws IOException {

        if (Cors.handle(ex)) return;

        try {
            // LIST USERS
            if (ex.getRequestMethod().equalsIgnoreCase("GET")) {
                List<User> users = service.getAllUsers();

                StringBuilder json = new StringBuilder("[");
                for (User u : users) {
                    json.append(String.format(
                            "{\"id\":%d,\"email\":\"%s\",\"role\":\"%s\"},",
                            u.getId(), u.getEmail(), u.getRole()
                    ));
                }
                if (!users.isEmpty()) json.setLength(json.length() - 1);
                json.append("]");

                respond(ex, json.toString());
            }

            // DELETE USER
            else if (ex.getRequestMethod().equalsIgnoreCase("DELETE")) {
                String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
                Long id = Long.parseLong(body.split("=")[1]);

                service.deleteUser(id);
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
