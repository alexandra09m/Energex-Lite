package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class ImbalancePriceVolume extends Point {
    // positive imbalance volume
    private Double positiveImbalanceVol;

    // negative imbalance volume
    private Double negativeImbalanceVol;

    ImbalancePriceVolume(int intervalIndex, Double positiveImbalanceVol, Double negativeImbalanceVol) {
        super(intervalIndex);
        this.positiveImbalanceVol = positiveImbalanceVol;
        this.negativeImbalanceVol = negativeImbalanceVol;
    }

    @Override
    public boolean isEmpty() {
        if (positiveImbalanceVol != null && negativeImbalanceVol != null)
            return false;
        else
            return true;
    }

    @Override
    public String validate(Point previous) {
        if (positiveImbalanceVol == null)
            return "PositiveImbalanceVol is null; interval skipped.";

        if (positiveImbalanceVol < 0)
            return "PositiveImbalanceVol " + positiveImbalanceVol + " is below the minimum " +
                    "allowed value 0; interval skipped.";

        if (negativeImbalanceVol == null)
            return "NegativeImbalanceVol is null; interval skipped.";

        if (negativeImbalanceVol < 0)
            return "NegativeImbalanceVol " + negativeImbalanceVol + " is below the minimum " +
                    "allowed value 0; interval skipped.";

        // valid point
        return null;
    }


    @Override
    public Point toEmpty() {
        return new ImbalancePriceVolume(getIntervalIndex(), null, null);
    }
}