package commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import repository.MarketDataRepository;
import simulationclock.SimulationClock;

import java.io.IOException;

public interface Command {
    public abstract void executeCommand(SimulationClock clock, CommandInput in,
                                        MarketDataRepository repo, ArrayNode out) throws
                                        IOException;
}


