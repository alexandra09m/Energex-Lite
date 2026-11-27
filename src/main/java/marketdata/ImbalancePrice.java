package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class ImbalancePrice extends Point {
    // positive imbalance price
    private Double positiveImbalancePrice;

    // negative imbalance price
    private Double negativeImbalancePrice;

    ImbalancePrice(final int intervalIndex, final Double positiveImbalancePrice,
                   final Double negativeImbalancePrice) {

        super(intervalIndex);
        this.positiveImbalancePrice = positiveImbalancePrice;
        this.negativeImbalancePrice = negativeImbalancePrice;
    }

    @Override
    public boolean isEmpty() {
        return positiveImbalancePrice == null || negativeImbalancePrice == null;
    }

    @Override
    public String validate(final Point previous) {
        if (positiveImbalancePrice == null) {
            return "PositiveImbalancePrice is null; interval skipped.";
        }

        final double limit = 15000;
        if (Math.abs(positiveImbalancePrice) > limit) {
            return "PositiveImbalancePrice " + positiveImbalancePrice + " exceeds the maximum "
                    + "allowed value 15000 EUR/MWh; interval skipped.";
        }

        if (negativeImbalancePrice == null) {
            return "NegativeImbalancePrice is null; interval skipped.";
        }

        if (Math.abs(negativeImbalancePrice) > limit) {
            return "NegativeImbalancePrice " + negativeImbalancePrice + " exceeds the maximum "
                    + "allowed value 15000 EUR/MWh; interval skipped.";
        }

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new ImbalancePrice(getIntervalIndex(), null, null);
    }
}
