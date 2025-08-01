package pattern;

import model.*;

public class StandardAuctionManager extends AuctionManager {

    @Override
    protected boolean validateBid(Bid bid) {
        return bid.getAmount() >= 100; // minimum bid threshold
    }

    @Override
    protected void processBid(AuctionSession session, Bid bid) {
        session.addBid(bid); // Also notifies observers
    }

    @Override
    protected void notifyOutcome(AuctionSession session) {
        Bid highest = session.getHighestBid();
        if (highest != null) {
            System.out.println("✅ The winner is: " + highest.getBidder().getUsername()
                    + " with a bid of $" + highest.getAmount());
        } else {
            System.out.println("No valid bids yet.");
        }
    }
}
