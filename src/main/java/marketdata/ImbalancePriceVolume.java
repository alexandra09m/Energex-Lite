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
}