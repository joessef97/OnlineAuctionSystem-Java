package model;

public class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void login() {
        System.out.println("Admin " + username + " logged in.");
    }
}
