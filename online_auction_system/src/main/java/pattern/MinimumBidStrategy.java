package pattern;

import model.Bid;

public class MinimumBidStrategy implements BidValidationStrategy {
    private double minimum;

    public MinimumBidStrategy(double minimum) {
        this.minimum = minimum;
    }

    @Override
    public boolean isValid(Bid bid) {
        return bid.getAmount() >= minimum;
    }
}
