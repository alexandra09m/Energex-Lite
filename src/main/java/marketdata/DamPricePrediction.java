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

    @Override
    public String validate(Point previous) {
        if (predictedPriceEurMwh == null)
            return "PredictedPriceEurMwh is null; interval skipped.";

        if (predictedPriceEurMwh < -500 || predictedPriceEurMwh > 4000)
            return "PredictedPriceEurMwh " + predictedPriceEurMwh + " is outside the market " +
                    "range [-500, 4000] EUR/MWh; interval skipped.";

        if (spikeProbability == null)
            return "SpikeProbability is null; interval skipped.";

        if (spikeProbability < 0.0 || spikeProbability > 1.0)
            return "SpikeProbability " + spikeProbability + " is outside the valid range " +
                    "[0.0, 1.0]; interval skipped.";

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new DamPricePrediction(getIntervalIndex(), null, null);
    }
}