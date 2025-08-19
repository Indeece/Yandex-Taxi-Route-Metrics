package ru.indeece.yandextaxischeduler.repository;

import io.micrometer.core.annotation.Timed;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.indeece.yandextaxischeduler.model.MomentPrice;

import java.util.List;

@Repository
public interface PriceRepository extends CrudRepository<MomentPrice, Long> {
    @Timed("gettingAllPrices")
    List<MomentPrice> findAll();
}
