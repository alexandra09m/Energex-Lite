package outputformat;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class GetWarningOutput extends BaseOutput {
    private String from;
    private String to;
    private List<DayDataOutput> data = null;
    private String message;

    public GetWarningOutput(final String command, final String timestamp, final String status,
                            final String from, final String to, final String message) {
        super(command, timestamp, status);

        this.from = from;
        this.to = to;
        this.message = message;
    }
}
