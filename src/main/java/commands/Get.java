package commands;

import com.fasterxml.jackson.databind.node.ArrayNode;
import fileio.CommandInput;
import fileio.CommandParametersInput;
import main.Main;
import marketdata.DailyDocument;
import marketdata.DataType;
import marketdata.Point;
import outputformat.DayDataOutput;
import outputformat.ErrorOutput;
import outputformat.GetWarningOutput;
import outputformat.SuccessOutput;
import repository.MarketDataRepository;
import simulationclock.SimulationClock;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Get implements Command {

    public void executeCommand(final SimulationClock clock, final CommandInput in,
                               final MarketDataRepository repo, final ArrayNode out)
            throws IOException {

        // update clock
        clock.advanceClock(in.getTimestamp());

        CommandParametersInput parameters = in.getParameters();

        DataType type = DataType.valueOf(parameters.getDataType());
        LocalDateTime fromLocalDateTime = null;
        LocalDateTime toLocalDateTime = null;
        String from = null;
        String to = null;

        // always a 15-minute interval
        final long intervalMinutes = 15;

        if (parameters.getTarget() != null) {
            // case: has target
            if (parameters.getTarget().equals("LATEST")) {
                fromLocalDateTime = repo.findLatestTimestamp(type);
            } else {
                fromLocalDateTime = LocalDateTime.parse(parameters.getTarget());
            }

            if (fromLocalDateTime != null) {
                toLocalDateTime = fromLocalDateTime.plusMinutes(intervalMinutes);

                from = fromLocalDateTime.toString();
                to = toLocalDateTime.toString();
            }
        } else {
            from = parameters.getStart();
            to = parameters.getEnd();

            fromLocalDateTime = LocalDateTime.parse(from);
            toLocalDateTime = LocalDateTime.parse(to);
        }

        if (parameters.getClientTier().equals("FREE")
                && parameters.getDataType().equals("DAM_PRICE_PREDICTION")) {
            String message = "Access denied: DAM_PRICE_PREDICTION requires PREMIUM subscription.";

            ErrorOutput error = new ErrorOutput(in.getCommand(), in.getTimestamp(), "ERROR", from,
                    to, message);

            out.add(Main.MAPPER.valueToTree(error));
            return;

        }

        // stores the points found, organized by day
        // used a LinkedHashMap, because it keeps order
        Map<LocalDate, List<Point>> validPoints = new LinkedHashMap<>();
        if (from != null && to != null) {
            LocalDateTime iter = fromLocalDateTime;

            while (iter.isBefore(toLocalDateTime)) {
                // "HH:mm"
                String time = iter.toLocalTime().toString();
                int intervalIndex = Point.getIndexFromString(time);

                LocalDate day = iter.toLocalDate();

                DailyDocument document = repo.getOrCreateDocument(type, day);
                Point point = document.getPoints().get(intervalIndex - 1);

                if (!point.isEmpty()) {
                    if (!validPoints.containsKey(day)) {
                        // add key if it's a new day
                        validPoints.put(day, new ArrayList<>());
                    }

                    // add new point
                    validPoints.get(day).add(point);
                }

                iter = iter.plusMinutes(intervalMinutes);
            }
        }

        // if there are no valid points in interval
        if (validPoints.isEmpty()) {
            String message = "Data is not yet available. Try again later.";
            GetWarningOutput warning = new GetWarningOutput(in.getCommand(), in.getTimestamp(),
                    "WARNING", from, to, message);

            out.add(Main.MAPPER.valueToTree(warning));
        } else {
            List<DayDataOutput> daysList = new ArrayList<>();

            // iterates through valid points and adds them (with json output format)
            for (Map.Entry<LocalDate, List<Point>> entry: validPoints.entrySet()) {
                DayDataOutput dayData = new DayDataOutput(parameters.getDataType(),
                        entry.getKey().toString(), entry.getValue());

                daysList.add(dayData);
            }

            SuccessOutput success = new SuccessOutput(in.getCommand(), in.getTimestamp(),
                    "SUCCESS", from, to, daysList);

            out.add(Main.MAPPER.valueToTree(success));
        }
    }
}
