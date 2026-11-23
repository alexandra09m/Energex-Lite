package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public final class DamPricePoint extends Point {
    // closure price of interval
    private Double priceAmount;

    DamPricePoint(int intervalIndex, Double priceAmount) {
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
}