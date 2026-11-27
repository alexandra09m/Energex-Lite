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

    ImbalancePrice(int intervalIndex, Double positiveImbalancePrice, Double negativeImbalancePrice) {
        super(intervalIndex);
        this.positiveImbalancePrice = positiveImbalancePrice;
        this.negativeImbalancePrice = negativeImbalancePrice;
    }

    @Override
    public boolean isEmpty() {
        if (positiveImbalancePrice != null && negativeImbalancePrice != null)
            return false;
        else
            return true;
    }

    @Override
    public String validate(Point previous) {
        if (positiveImbalancePrice == null)
            return "PositiveImbalancePrice is null; interval skipped.";

        if (Math.abs(positiveImbalancePrice) > 15000)
            return "PositiveImbalancePrice " + positiveImbalancePrice + " exceeds the maximum " +
                    "allowed value 15000 EUR/MWh; interval skipped.";

        if (negativeImbalancePrice == null)
            return "NegativeImbalancePrice is null; interval skipped.";

        if (Math.abs(negativeImbalancePrice) > 15000)
            return "NegativeImbalancePrice " + negativeImbalancePrice + " exceeds the maximum " +
                    "allowed value 15000 EUR/MWh; interval skipped.";

        // valid point
        return null;
    }


    @Override
    public Point toEmpty() {
        return new ImbalancePrice(getIntervalIndex(), null, null);
    }
}