package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public final class DamPricePrediction extends Point {
    // predicted closure price of interval
    private Double predictedPriceEurMwh;

    // probability of price spike in interval
    private Double spikeProbability;

    public DamPricePrediction(int intervalIndex, Double predictedPriceEurMwh, Double spikeProbability) {
        super(intervalIndex);
        this.predictedPriceEurMwh = predictedPriceEurMwh;
        this.spikeProbability = spikeProbability;
    }

    @Override
    public boolean isEmpty() {
        if (predictedPriceEurMwh != null && spikeProbability != null)
            return false;
        else
            return true;
    }
}