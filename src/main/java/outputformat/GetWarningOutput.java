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

    public GetWarningOutput(String command, String timestamp, String status, String from,
                            String to, String message) {
        super(command, timestamp, status);

        this.from = from;
        this.to = to;
        this.message = message;
    }
}
