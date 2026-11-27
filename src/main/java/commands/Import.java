package commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import fileio.MarketDataInput;
import main.Main;
import outputformat.IngestWarningOutput;
import repository.MarketDataRepository;
import marketdata.DailyDocument;
import marketdata.DataType;
import marketdata.Point;
import marketdata.PointFactory;
import simulationclock.SimulationClock;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public final class Import implements Command {

    @Override
    public void executeCommand(final SimulationClock clock, final CommandInput in,
                               final MarketDataRepository repo, final ArrayNode out)
            throws IOException {

        // update clock
        clock.advanceClock(in.getTimestamp());

        // if ingestion is inactive, it doesn't store new data in repo
        if (!clock.isIngestion()) {
            return;
        }

        // takes data list from input
        List<MarketDataInput> dataList = in.getParameters().getData();
        if (dataList == null) {
            return;
        }

        for (MarketDataInput data: dataList) {
            DataType type = DataType.valueOf(data.id());
            LocalDate date = LocalDate.parse(data.date());

            Point point = PointFactory.createFromInput(type, data);
            DailyDocument document = repo.getOrCreateDocument(type, date);

            // for GRID_LOAD
            Point previous = document.findPreviousValid(point.getIntervalIndex());

            // if point is valid, set it in document
            String message = point.validate(previous);
            if (message == null) {
                document.setPoint(point);
            } else {
                document.setPoint(point.toEmpty());

                IngestWarningOutput warning = new IngestWarningOutput(in.getCommand(),
                        in.getTimestamp(), "WARNING", data.id(), data.date(), point.getInterval(),
                        point.getIntervalIndex(), message);

                out.add(Main.MAPPER.valueToTree(warning));
            }
        }
    }
}
