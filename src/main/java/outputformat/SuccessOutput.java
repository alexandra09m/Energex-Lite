package outputformat;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class SuccessOutput extends BaseOutput{
    private String from;
    private String to;
    private List<DayDataOutput> data;

    public SuccessOutput(String command, String timestamp, String status, String from, String to,
                         List<DayDataOutput> data) {
        super(command, timestamp, status);

        this.from = from;
        this.to = to;
        if (data == null)
            this.data = null;
        else
            this.data = new ArrayList<>(data);
    }
}
