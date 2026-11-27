package commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import repository.MarketDataRepository;
import simulationclock.SimulationClock;

import java.io.IOException;

public final class StartImport implements Command {
    @Override
    public void executeCommand(final SimulationClock clock, final CommandInput in,
                               final MarketDataRepository repo, final ArrayNode out)
            throws IOException {

        clock.startImport(in.getTimestamp());
    }
}
