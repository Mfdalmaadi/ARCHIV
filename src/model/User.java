package model;

public abstract class User {
    protected Long id;
    protected String email;
    protected String password;
    protected String role;

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
