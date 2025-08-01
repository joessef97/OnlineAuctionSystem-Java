package pattern;

import model.*;

public abstract class AuctionManager {
    public final void runAuction(AuctionSession session, Bid bid) {
        if (validateBid(bid)) {
            processBid(session, bid);
            notifyOutcome(session);
        } else {
            System.out.println("Bid rejected: does not meet validation.");
        }
    }

    protected abstract boolean validateBid(Bid bid);
    protected abstract void processBid(AuctionSession session, Bid bid);
    protected abstract void notifyOutcome(AuctionSession session);
}
