package simulationclock;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public final class SimulationClock {
    private LocalDateTime lastTime = null;
    private long ticks = 0;
    private boolean ingestion = false;

    // advances the simulated clock based on the timestamp received
    public void advanceClock(final String timestamp) {
        LocalDateTime currTime = LocalDateTime.parse(timestamp);

        if (lastTime != null) {
            // add number of minutes passed to ticks
            ticks += Duration.between(lastTime, currTime).toMinutes();
        }

        lastTime = currTime;
    }

    // starts automatic ingestion
    public void startImport(final String timestamp) {
        advanceClock(timestamp);
        ingestion = true;
    }

    // stops automatic ingestion
    public void stopImport(final String timestamp) {
        advanceClock(timestamp);
        ingestion = false;
    }
}
