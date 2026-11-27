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

    public DamPricePrediction(final int intervalIndex, final Double predictedPriceEurMwh,
                              final Double spikeProbability) {

        super(intervalIndex);
        this.predictedPriceEurMwh = predictedPriceEurMwh;
        this.spikeProbability = spikeProbability;
    }

    @Override
    public boolean isEmpty() {
        return predictedPriceEurMwh == null || spikeProbability == null;
    }

    @Override
    public String validate(final Point previous) {
        if (predictedPriceEurMwh == null) {
            return "PredictedPriceEurMwh is null; interval skipped.";
        }

        final double leftLimitPrice = -500D;
        final double rightLimitPrice = 4000D;
        if (predictedPriceEurMwh < leftLimitPrice || predictedPriceEurMwh > rightLimitPrice) {
            return "PredictedPriceEurMwh " + predictedPriceEurMwh + " is outside the market "
                    + "range [-500, 4000] EUR/MWh; interval skipped.";
        }

        if (spikeProbability == null) {
            return "SpikeProbability is null; interval skipped.";
        }

        final double leftLimitSpike = 0.0;
        final double rightLimitSpike = 1.0;
        if (spikeProbability < leftLimitSpike || spikeProbability > rightLimitSpike) {
            return "SpikeProbability " + spikeProbability + " is outside the valid range "
                    + "[0.0, 1.0]; interval skipped.";
        }

        // valid point
        return null;
    }

    @Override
    public Point toEmpty() {
        return new DamPricePrediction(getIntervalIndex(), null, null);
    }
}
