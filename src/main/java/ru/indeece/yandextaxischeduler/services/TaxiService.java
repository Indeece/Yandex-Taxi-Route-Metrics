package ru.indeece.yandextaxischeduler.services;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.indeece.yandextaxischeduler.apiclient.TaxiApiClient;
import ru.indeece.yandextaxischeduler.model.Coordinate;
import ru.indeece.yandextaxischeduler.model.MomentPrice;
import ru.indeece.yandextaxischeduler.model.Price;
import ru.indeece.yandextaxischeduler.properties.YandexProperties;
import ru.indeece.yandextaxischeduler.repository.PriceRepository;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TaxiService {
    private final YandexProperties properties;
    private final TaxiApiClient taxiApiClient;
    private final PriceRepository priceRepository;
    private AtomicInteger priceMetric;

    public TaxiService(YandexProperties properties, TaxiApiClient taxiApiClient,
                       PriceRepository priceRepository, MeterRegistry meterRegistry) {
        this.properties = properties;
        this.taxiApiClient = taxiApiClient;
        this.priceRepository = priceRepository;
        priceMetric = new AtomicInteger();
        meterRegistry.gauge("price_taxi", priceMetric);
    }

    public void getPrice(Coordinate startPoint, Coordinate endPoint) {
        String rll = startPoint.toString() + "~" + endPoint.toString();
        String clid = properties.getClid();
        String apiKey = properties.getApiKey();



        Price currentPrice = taxiApiClient.getPrice(clid, apiKey, rll);

        if (currentPrice.getOptions().isEmpty()) {
            throw new RuntimeException("Options are empty");
        }

        double price = currentPrice.getOptions().get(0).getPrice();
        priceMetric.set((int)price);

        MomentPrice momentPrice = new MomentPrice(
                LocalDateTime.now(ZoneId.of("Europe/Moscow")),
                price
        );

        priceRepository.save(momentPrice);
    }

    public List<MomentPrice> getAllPrices() {
        return priceRepository.findAll();
    }
}
