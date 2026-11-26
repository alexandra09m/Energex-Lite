package outputformat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class IngestWarningOutput extends BaseOutput {
    private String id;
    private String date;
    private String interval;
    private int intervalIndex;
    private String message;

    public IngestWarningOutput(String command, String timestamp, String status, String id,
                               String date, String interval, int intervalIndex, String message) {
        super(command, timestamp, status);

        this.id = id;
        this.date = date;
        this.interval = interval;
        this.intervalIndex = intervalIndex;
        this.message = message;
    }
}
