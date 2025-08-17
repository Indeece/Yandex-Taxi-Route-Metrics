package ru.indeece.yandextaxischeduler.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.indeece.yandextaxischeduler.model.MomentPrice;
import ru.indeece.yandextaxischeduler.services.TaxiService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PriceController {
    private final TaxiService taxiService;

    @GetMapping("/prices")
    public ResponseEntity<List<MomentPrice>> getMomentPrices() {
        return ResponseEntity.ok(taxiService.getAllPrices());
    }
}
