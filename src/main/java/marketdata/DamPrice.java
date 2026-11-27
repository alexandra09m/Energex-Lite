package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class DamPrice extends Point {
    // closure price of interval
    private Double priceAmount;

    DamPrice(int intervalIndex, Double priceAmount) {
        super(intervalIndex);
        this.priceAmount = priceAmount;
    }

    @Override
    public boolean isEmpty() {
        if (priceAmount != null)
            return false;
        else
            return true;
    }

    @Override
    public String validate(Point previous) {
        if (priceAmount == null)
            return "PriceAmount is null; interval skipped.";

        if (priceAmount < -500 || priceAmount > 4000)
            return "PriceAmount " + priceAmount + " is outside the market range [-500, 4000] " +
                    "EUR/MWh; interval skipped.";

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new DamPrice(getIntervalIndex(), null);
    }
}