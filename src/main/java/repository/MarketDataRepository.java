package repository;

import marketdata.DataType;
import marketdata.DailyDocument;
import marketdata.Point;
import templateloader.TemplateLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class MarketDataRepository {
    private final Map<DataType, TreeMap<LocalDate, DailyDocument>> repo = new HashMap<>();
    private final TemplateLoader loader = new TemplateLoader();

    // initialize a TreeMap for every enum type
    public MarketDataRepository() {
        for (DataType type: DataType.values()) {
            repo.put(type, new TreeMap<LocalDate, DailyDocument>());
        }
    }

    public DailyDocument getOrCreateDocument(final DataType type, final LocalDate date)
            throws IOException {
        TreeMap<LocalDate, DailyDocument> tree = repo.get(type);
        DailyDocument document = tree.get(date);

        // create document if it doesn't exist and put it into tree
        if (document == null) {
            document = loader.loadTemplate(type, date);
            tree.put(date, document);
        }

        return document;
    }

    public LocalDateTime findLatestTimestamp(final DataType type) {
        TreeMap<LocalDate, DailyDocument> tree = repo.get(type);

        // iterates through documents from oldest to newer
        for (Map.Entry<LocalDate, DailyDocument> entry: tree.descendingMap().entrySet()) {
            LocalDate date = entry.getKey();
            List<Point> points = entry.getValue().getPoints();

            for (int i = points.size() - 1; i >= 0; i--) {
                Point point = points.get(i);
                if (!point.isEmpty()) {
                    String time = Point.getStringFromIndex(point.getIntervalIndex());
                    return LocalDateTime.parse(date + "T" + time);
                }
            }
        }

        return null;
    }

    public void insertPoint(final DataType type, final LocalDate date, final Point point)
            throws IOException {
        DailyDocument document = getOrCreateDocument(type, date);
        document.setPoint(point);
    }
}
