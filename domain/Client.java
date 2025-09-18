package domain;

import java.util.UUID;

public class Client {
    private UUID id;
    private String role;
    private String fullName;
    private String email;
    private String password;

    public Client(UUID id,String role, String fullName, String email, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public UUID getId() {
        return id;
    }
    public String getRole(){
        return role;
    }
    public String setRole(String role){
        return this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Client{" + "id=" + id + ", fullName='" + fullName + "', email='" + email + "'}";
    }
}
