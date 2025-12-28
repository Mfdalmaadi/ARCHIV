package model;

public class Client extends User {
    public Client(Long id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = "CLIENT";
    }

    public Client(Long id, String email) {
        this.id = id;
        this.email = email;
        this.role = "CLIENT";
    }
}
