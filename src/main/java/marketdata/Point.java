package marketdata;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonPropertyOrder({"interval", "intervalIndex"})
public abstract class Point {
    private static final int INTERVAL_MINUTES = 15;
    private static final int MINUTES_PER_HOUR = 60;
    private static final int HOURS_PER_DAY = 24;

    private static final int HOUR_START_INDEX = 0;
    private static final int HOUR_END_INDEX = 2;
    private static final int MINUTE_START_INDEX = 3;
    private static final int MINUTE_END_INDEX = 5;

    private static final int TWO_DIGITS = 10;

    private int intervalIndex;

    // return true if no value has been stored in this point(as null)
    // otherwise false
    @JsonIgnore
    public abstract boolean isEmpty();

    // returns null if point is valid, otherwise a specific warning
    public abstract String validate(Point previous);

    // returns an empty point instance of the same type
    public abstract Point toEmpty();

    public String getInterval() {
        return getIntervalFromIndex(intervalIndex);
    }

    public static int getIndexFromString(final String str) {
        int hour = Integer.parseInt(str.substring(HOUR_START_INDEX, HOUR_END_INDEX));
        int minute = Integer.parseInt(str.substring(MINUTE_START_INDEX, MINUTE_END_INDEX));

        // add 1 because the first interval starts with 1, not 0
        return (hour * MINUTES_PER_HOUR + minute) / INTERVAL_MINUTES + 1;
    }

    public static String getStringFromIndex(final int intervalIndex) {
        int totalMin = (intervalIndex - 1) * INTERVAL_MINUTES;
        int hour = (totalMin / MINUTES_PER_HOUR) % HOURS_PER_DAY;
        int minute = totalMin % MINUTES_PER_HOUR;

        String hourStr = (hour < TWO_DIGITS ? "0" : "") + hour;
        String minuteStr = (minute < TWO_DIGITS ? "0" : "") + minute;

        return hourStr + ":" + minuteStr;
    }

    // returns interval for output from an index
    public static String getIntervalFromIndex(final int intervalIndex) {
        return getStringFromIndex(intervalIndex) + " - " + getStringFromIndex(intervalIndex + 1);
    }
}
