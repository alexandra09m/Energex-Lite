package outputformat;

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

    public IngestWarningOutput(final String command, final String timestamp, final String status,
                               final String id, final String date, final String interval,
                               final int intervalIndex, final String message) {
        super(command, timestamp, status);

        this.id = id;
        this.date = date;
        this.interval = interval;
        this.intervalIndex = intervalIndex;
        this.message = message;
    }
}
