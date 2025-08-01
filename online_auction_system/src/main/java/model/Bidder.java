package model;

import pattern.Observer;

public class Bidder extends User implements Observer {
    public Bidder(String username, String password) {
        super(username, password);
    }

    @Override
    public void login() {
        System.out.println("Bidder " + username + " logged in.");
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + username + ": " + message);
    }
}
