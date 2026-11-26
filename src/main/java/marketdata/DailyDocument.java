package marketdata;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;


// to skip reading unnecessary fields in documents
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyDocument {
    private DataType dataType;
    private String biddingZoneDomain;
    private String periodStart;
    private String periodEnd;
    private String resolution;

    // points aren't loaded from template
    @JsonIgnore
    private List<Point> points;

    // sets point in List (ordered by index)
    public void setPoint(Point point) {
        int intervalIndex = point.getIntervalIndex() - 1;
        points.set(intervalIndex, point);
    }

    public Point findPreviousValid(int intervalIndex) {
        for (int i = intervalIndex - 2; i >= 0; i--) {
            Point point = points.get(i);

            if (point.isEmpty() == false) {
                return point;
            }
        }

        return null;
    }
}