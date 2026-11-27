package templateloader;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NoArgsConstructor;

import marketdata.DataType;
import marketdata.DailyDocument;
import marketdata.Point;
import marketdata.DamPrice;
import marketdata.DamPricePrediction;
import marketdata.GridLoad;
import marketdata.GridLoadPrediction;
import marketdata.ImbalancePrice;
import marketdata.ImbalanceVolume;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
public final class TemplateLoader {

    public DailyDocument loadTemplate(final DataType type, final LocalDate date)
            throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("./template/" + type.getJsonName() + ".json");
        DailyDocument document = mapper.readValue(file, DailyDocument.class);
        document.setDataType(type);

        final int pointsInADay = 96;

        List<Point> points = new ArrayList<>();
        for (int i = 1; i <= pointsInADay; i++) {
            points.add(createEmptyPoint(type, i));
        }

        document.setPoints(points);

        ZoneId romania = ZoneId.of("Europe/Bucharest");

        // 00:00 start of the day
        ZonedDateTime start = date.atStartOfDay(romania);

        // 23:59 end of the day
        ZonedDateTime end = date.plusDays(1).atStartOfDay(romania).minusMinutes(1);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

        // transforms in UTC
        document.setPeriodStart(start.withZoneSameInstant(ZoneOffset.UTC).format(format));
        document.setPeriodEnd(end.withZoneSameInstant(ZoneOffset.UTC).format(format));

        return document;
    }

    private Point createEmptyPoint(final DataType type, final int intervalIndex) {
        Point point = switch (type) {
            case DAM_PRICE -> new DamPrice();
            case DAM_PRICE_PREDICTION -> new DamPricePrediction();
            case GRID_LOAD -> new GridLoad();
            case GRID_LOAD_PREDICTION -> new GridLoadPrediction();
            case IMBALANCE_PRICE -> new ImbalancePrice();
            case IMBALANCE_VOLUME -> new ImbalanceVolume();
            default -> throw new IllegalArgumentException("Wrong type: " + type);
        };

        point.setIntervalIndex(intervalIndex);
        return point;
    }
}
