package com.rec.stock.repository;

import com.rec.stock.model.PricePoint;
import com.rec.stock.model.PricePointDataJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface StockJpaRespository extends JpaRepository<PricePointDataJpa,Integer> {
    public Optional<PricePointDataJpa> findFirstByTickerIgnoreCaseOrderByTimestampDesc(String ticker);

}
