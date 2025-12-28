package model;

public class Admin extends User {
    public Admin(Long id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = "ADMIN";
    }

    public Admin(Long id, String email) {
        this.id = id;
        this.email = email;
        this.role = "ADMIN";
    }
}
