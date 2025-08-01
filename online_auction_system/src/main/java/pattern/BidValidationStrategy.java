package pattern;

import model.Bid;

public interface BidValidationStrategy {
    boolean isValid(Bid bid);
}
