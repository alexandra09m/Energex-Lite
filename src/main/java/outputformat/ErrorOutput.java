package outputformat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ErrorOutput extends BaseOutput {
    private String from;
    private String to;
    private String message;

    public ErrorOutput(final String command, final String timestamp, final String status,
                       final String from, final String to, final String message) {
        super(command, timestamp, status);

        this.from = from;
        this.to = to;
        this.message = message;
    }
}
