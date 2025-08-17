package ru.indeece.yandextaxischeduler.apiclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.indeece.yandextaxischeduler.model.Price;

@FeignClient(name = "yandexclient", url = "${yandex.url}")
public interface TaxiApiClient {
    @GetMapping
    Price getPrice(@RequestParam String clid, String apiKey, String rll);
}
