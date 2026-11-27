package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class ImbalanceVolume extends Point {
    // positive imbalance volume
    private Double positiveImbalanceVol;

    // negative imbalance volume
    private Double negativeImbalanceVol;

    ImbalanceVolume(final int intervalIndex, final Double positiveImbalanceVol,
                    final Double negativeImbalanceVol) {
        super(intervalIndex);
        this.positiveImbalanceVol = positiveImbalanceVol;
        this.negativeImbalanceVol = negativeImbalanceVol;
    }

    @Override
    public boolean isEmpty() {
        return positiveImbalanceVol == null || negativeImbalanceVol == null;
    }

    @Override
    public String validate(final Point previous) {
        if (positiveImbalanceVol == null) {
            return "PositiveImbalanceVol is null; interval skipped.";
        }

        if (positiveImbalanceVol < 0) {
            return "PositiveImbalanceVol " + positiveImbalanceVol + " is below the minimum "
                    + "allowed value 0; interval skipped.";
        }

        if (negativeImbalanceVol == null) {
            return "NegativeImbalanceVol is null; interval skipped.";
        }

        if (negativeImbalanceVol < 0) {
            return "NegativeImbalanceVol " + negativeImbalanceVol + " is below the minimum "
                    + "allowed value 0; interval skipped.";
        }

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new ImbalanceVolume(getIntervalIndex(), null, null);
    }
}
