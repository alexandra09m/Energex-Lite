package outputformat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ErrorOutput extends BaseOutput {
    private String from;
    private String to;
    private String message;

    public ErrorOutput(String command, String timestamp, String status, String from, String to,
                       String message) {
        super(command, timestamp, status);

        this.from = from;
        this.to = to;
        this.message = message;
    }
}
