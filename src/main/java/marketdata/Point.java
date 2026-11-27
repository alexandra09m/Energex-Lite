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

    public static int getIndexFromString(String str) {
        int hour = Integer.parseInt(str.substring(0, 2));
        int minute = Integer.parseInt(str.substring(3, 5));

        // add 1 because the first interval starts with 1, not 0
        return (hour * 60 + minute) / 15 + 1;
    }

    public static String getStringFromIndex(int intervalIndex) {
        int totalMin = (intervalIndex - 1) * 15;
        int hour = (totalMin / 60) % 24;
        int minute = totalMin % 60;

        String hourStr = (hour < 10 ? "0" : "") + hour;
        String minuteStr = (minute < 10 ? "0" : "") + minute;

        return hourStr + ":" + minuteStr;
    }

    // returns interval for output from an index
    public static String getIntervalFromIndex(int intervalIndex) {
        return getStringFromIndex(intervalIndex) + " - " + getStringFromIndex(intervalIndex + 1);
    }

}