package marketdata;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DataType {
    DAM_PRICE("dam_prices", "EUR", "MWH", null),
    DAM_PRICE_PREDICTION("dam_prices_prediction", "EUR", "MWH", null),
    GRID_LOAD("grid_load", null, null, "MWH"),
    GRID_LOAD_PREDICTION("grid_load_prediction", null, null, "MWH"),
    IMBALANCE_PRICE("imbalance_prices", "EUR", "MWH", null),
    IMBALANCE_VOLUME("imbalance_volumes", null, null, "MWH");

    private final String jsonName;
    private final String currencyUnit;
    private final String priceMeasureUnit;
    private final String quantityMeasureUnit;

    // static in order to get it without creating it beforehand
    public static DataType getType(String str) {
        for (DataType type: DataType.values()) {
            if (type.jsonName.equalsIgnoreCase(str)) {
                return type;
            }
        }

        return null;
    }
}