package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class DamPrice extends Point {
    // closure price of interval
    private Double priceAmount;

    DamPrice(final int intervalIndex, final Double priceAmount) {
        super(intervalIndex);
        this.priceAmount = priceAmount;
    }

    @Override
    public boolean isEmpty() {
        return priceAmount == null;
    }

    @Override
    public String validate(final Point previous) {
        if (priceAmount == null) {
            return "PriceAmount is null; interval skipped.";
        }

        final double leftLimitPrice = -500;
        final double rightLimitPrice = 4000;
        if (priceAmount < leftLimitPrice || priceAmount > rightLimitPrice) {
            return "PriceAmount " + priceAmount + " is outside the market range [-500, 4000] "
                    + "EUR/MWh; interval skipped.";
        }

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new DamPrice(getIntervalIndex(), null);
    }
}
