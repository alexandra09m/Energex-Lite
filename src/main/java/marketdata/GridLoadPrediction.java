package marketdata;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class GridLoadPrediction extends Point {
    // volume of national consumption
    private Double quantity;

    // mandatory power reserved for interval
    @JsonIgnore
    private Double reserveRequiredMwh;

    GridLoadPrediction(final int intervalIndex, final Double quantity,
                       final Double reserveRequiredMwh) {
        super(intervalIndex);
        this.quantity = quantity;
        this.reserveRequiredMwh = reserveRequiredMwh;
    }

    @Override
    public boolean isEmpty() {
        return quantity == null || reserveRequiredMwh == null;
    }

    @Override
    public String validate(final Point previous) {
        if (quantity == null) {
            return "Quantity is null; interval skipped.";
        }

        if (quantity < 0) {
            return "Quantity " + quantity + " is below the minimum allowed value 0; interval "
                    + "skipped.";
        }

        if (reserveRequiredMwh == null) {
            return "ReservesRequiredMW is null; interval skipped.";
        }

        if (reserveRequiredMwh <= 0) {
            return "ReservesRequiredMW " + reserveRequiredMwh + " is not positive; interval "
                    + "skipped.";
        }

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new GridLoadPrediction(getIntervalIndex(), null, null);
    }
}
