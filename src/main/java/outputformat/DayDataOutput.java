package outputformat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import marketdata.Point;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DayDataOutput {
    private String id;
    private String date;
    private List<Point> data;
}
