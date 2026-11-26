package commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import repository.MarketDataRepository;
import simulationclock.SimulationClock;

import java.io.IOException;

public class StopImport implements Command {
    @Override
    public void executeCommand(SimulationClock clock, CommandInput in, MarketDataRepository repo,
                               ArrayNode out) throws IOException {
        clock.stopImport(in.getTimestamp());
    }
}
