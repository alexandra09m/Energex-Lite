package repository;

import com.sun.source.tree.Tree;
import marketdata.DataType;
import marketdata.DailyDocument;
import marketdata.Point;
import templateloader.TemplateLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MarketDataRepository {
    private final Map<DataType, TreeMap<LocalDate, DailyDocument>> repo = new HashMap<>();
    private final TemplateLoader loader = new TemplateLoader();

    // initialize a TreeMap for every enum type
    public MarketDataRepository() {
        for (DataType type: DataType.values()) {
            repo.put(type, new TreeMap<LocalDate, DailyDocument>());
        }
    }

    public DailyDocument getOrCreateDocument(DataType type, LocalDate date) throws IOException {
        TreeMap<LocalDate, DailyDocument> tree = repo.get(type);
        DailyDocument document = tree.get(date);

        // create document if it doesn't exist and put it into tree
        if (document == null) {
            document = loader.loadTemplate(type, date);
            tree.put(date, document);
        }

        return document;
    }
}
