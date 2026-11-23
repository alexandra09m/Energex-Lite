package marketdata;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Point {
    private int intervalIndex;

    // return true if no value has been stored in this point(as null)
    // otherwise false
    public abstract boolean isEmpty();
}