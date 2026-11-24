package templateloader;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NoArgsConstructor;

import marketdata.DataType;
import marketdata.DailyDocument;
import marketdata.Point;
import marketdata.DamPricePoint;
import marketdata.DamPricePrediction;
import marketdata.GridLoadPoint;
import marketdata.GridLoadPrediction;
import marketdata.ImbalancePricePoint;
import marketdata.ImbalancePriceVolume;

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

    public DailyDocument loadTemplate(DataType type, LocalDate date) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("./template/" + type.getJsonName() + ".json");
        DailyDocument document = mapper.readValue(file, DailyDocument.class);
        document.setDataType(type);

        List<Point> points = new ArrayList<>();
        for (int i = 1; i <= 96; i++) {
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

    private Point createEmptyPoint(DataType type, int intervalIndex) {
        Point point = switch (type) {
            case DAM_PRICE -> new DamPricePoint();
            case DAM_PRICE_PREDICTION -> new DamPricePrediction();
            case GRID_LOAD -> new GridLoadPoint();
            case GRID_LOAD_PREDICTION -> new GridLoadPrediction();
            case IMBALANCE_PRICE -> new ImbalancePricePoint();
            case IMBALANCE_VOLUME -> new ImbalancePriceVolume();
            default -> throw new IllegalArgumentException("Wrong type: " + type);
        };

        point.setIntervalIndex(intervalIndex);
        return point;
    }
}
