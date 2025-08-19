package ru.indeece.yandextaxischeduler.scheduler;

import io.micrometer.core.annotation.Timed;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.indeece.yandextaxischeduler.model.Coordinate;
import ru.indeece.yandextaxischeduler.properties.CoordinateProperties;
import ru.indeece.yandextaxischeduler.services.TaxiService;

@Service
@RequiredArgsConstructor
public class YandexScheduler {
    private final CoordinateProperties coordinateProperties;
    private final TaxiService taxiService;

    @Timed("schedulerTaxi")
    @Scheduled(fixedDelay = 30_000)
    public void updatePrice() {

        Coordinate startPoint = new Coordinate(
                coordinateProperties.getStartLatitude(),
                coordinateProperties.getStartLongitude()
        );

        Coordinate endPoint = new Coordinate(
                coordinateProperties.getFinishLatitude(),
                coordinateProperties.getFinishLongitude()
        );

        taxiService.getPrice(startPoint, endPoint);
    }
}
