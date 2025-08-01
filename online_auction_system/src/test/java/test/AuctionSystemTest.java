package test;

import model.*;
import pattern.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuctionSystemTest {

    @Test
    public void testMinimumBidAccepted() {
        Bidder bidder = new Bidder("testUser", "pass");
        Bid bid = new Bid(bidder, 150.0);
        BidValidationStrategy strategy = new MinimumBidStrategy(100.0);

        assertTrue(strategy.isValid(bid));
    }

    @Test
    public void testMinimumBidRejected() {
        Bidder bidder = new Bidder("testUser", "pass");
        Bid bid = new Bid(bidder, 80.0);
        BidValidationStrategy strategy = new MinimumBidStrategy(100.0);

        assertFalse(strategy.isValid(bid));
    }

    @Test
    public void testAuctionWinner() {
        AuctionSession session = new AuctionSession("Phone");
        Bidder a = new Bidder("Ali", "123");
        Bidder b = new Bidder("Sara", "456");

        session.addBid(new Bid(a, 120));
        session.addBid(new Bid(b, 150));

        Bid winner = session.getHighestBid();
        assertEquals("Sara", winner.getBidder().getUsername());
        assertEquals(150, winner.getAmount(), 0.01);
    }
}
