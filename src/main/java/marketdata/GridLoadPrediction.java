package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class GridLoadPrediction extends Point {
    // volume of national consumption
    private Double quantity;

    // mandatory power reserved for interval
    private Double reserveRequiredMwh;

    GridLoadPrediction(int intervalIndex, Double quantity, Double reserveRequiredMwh) {
        super(intervalIndex);
        this.quantity = quantity;
        this.reserveRequiredMwh = reserveRequiredMwh;
    }

    @Override
    public boolean isEmpty() {
        if (quantity != null && reserveRequiredMwh != null)
            return false;
        else
            return true;
    }
}