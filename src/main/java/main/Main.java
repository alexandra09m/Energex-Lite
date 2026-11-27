package main;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import commands.Command;
import commands.CommandFactory;
import fileio.CommandInput;
import fileio.InputLoader;
import repository.MarketDataRepository;
import simulationclock.SimulationClock;

import java.io.File;
import java.io.IOException;

/**
 * The entry point to this homework. It runs the checker that tests your implementation.
 */
public final class Main {

    private Main() {
    }

    public static final ObjectMapper MAPPER = new ObjectMapper();
    public static final ObjectWriter WRITER = MAPPER.writer().withDefaultPrettyPrinter();

    /**
     * @param inputPath input file path
     * @param outputPath output file path
     * @throws IOException when files cannot be loaded.
     */
    public static void action(final String inputPath,
                              final String outputPath) throws IOException {

        InputLoader inputLoader = new InputLoader(inputPath);
        ArrayNode output = MAPPER.createArrayNode();

        // TODO Implement your function here
        SimulationClock clock = new SimulationClock();
        MarketDataRepository repo = new MarketDataRepository();

        for (CommandInput commandInput: inputLoader.getCommands()) {
            Command command = CommandFactory.createCommand(commandInput.getCommand());
            command.executeCommand(clock, commandInput, repo, output);
        }

        File outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        WRITER.writeValue(outputFile, output);
    }
}
