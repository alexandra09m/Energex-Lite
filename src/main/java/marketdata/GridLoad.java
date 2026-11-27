package marketdata;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class GridLoad extends Point {
    // volume of national consumption
    private Double quantity;

    // mandatory power reserved for interval
    @JsonIgnore
    private Double reserveRequiredMwh;

    GridLoad(int intervalIndex, Double quantity, Double reserveRequiredMwh) {
        super(intervalIndex);
        this.quantity = quantity;
        this.reserveRequiredMwh = reserveRequiredMwh;
    }

    @Override
    public boolean isEmpty() {
        if (quantity != null)
            return false;
        else
            return true;
    }

    @Override
    public String validate(Point previous) {
        if (quantity == null)
            return "Quantity is null; interval skipped.";

        if (quantity < 0)
            return "Quantity " + quantity + " is below the minimum allowed value 0; interval " +
                    "skipped.";

        if (previous != null) {
            GridLoad prev = (GridLoad) previous;
            if (Math.abs(quantity - prev.getQuantity()) > 10000)
                return "Quantity change exceeds 10000 MW compared with the previous interval; " +
                    "interval skipped.";
        }

        // valid point
        return null;
    }


    @Override
    public Point toEmpty() {
        return new GridLoad(getIntervalIndex(), null, null);
    }
}