package model;

import pattern.Observer;
import pattern.Subject;

import java.util.ArrayList;
import java.util.List;

public class AuctionSession implements Subject {
    private String itemName;
    private List<Bid> bids;
    private List<Observer> observers;

    public AuctionSession(String itemName) {
        this.itemName = itemName;
        this.bids = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public void addBid(Bid bid) {
        bids.add(bid);
        notifyObservers("New bid placed: $" + bid.getAmount() + " by " + bid.getBidder().getUsername());
    }

    public Bid getHighestBid() {
        Bid highest = null;
        for (Bid bid : bids) {
            if (highest == null || bid.getAmount() > highest.getAmount()) {
                highest = bid;
            }
        }
        return highest;
    }

    public String getItemName() {
        return itemName;
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }

    // ✅ This was missing or mispositioned in your version
    public List<Bid> getAllBids() {
        return bids;
    }
}
