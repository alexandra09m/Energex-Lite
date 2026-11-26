package marketdata;

import fileio.MarketDataInput;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class PointFactory {
    public static Point createFromInput(DataType type, MarketDataInput in) {
        int interval = Point.getIndexFromString(in.interval());

        switch(type) {
            case DAM_PRICE:
                return new DamPrice(interval, in.priceAmount());

            case DAM_PRICE_PREDICTION:
                return new DamPricePrediction(interval,
                    in.predictedPriceEurMwh(), in.spikeProbability());

            case GRID_LOAD: {
                Double quantity = in.quantity() == null ? null : in.quantity().doubleValue();
                return new GridLoad(interval, quantity, in.reservesRequiredMW());
            }

            case GRID_LOAD_PREDICTION: {
                Double quantity = in.quantity() == null ? null : in.quantity().doubleValue();
                return new GridLoadPrediction(interval, quantity, in.reservesRequiredMW());
            }

            case IMBALANCE_PRICE:
                return new ImbalancePricePoint(interval, in.positiveImbalancePrice(),
                        in.negativeImbalancePrice());

            case IMBALANCE_VOLUME:
                return new ImbalancePriceVolume(interval, in.positiveImbalanceVol(),
                        in.negativeImbalanceVol());

            default:
                // unchecked error
                throw new IllegalArgumentException("Wrong type: " + type);
        }
    }
}
