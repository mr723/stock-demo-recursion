package com.rec.stock.controller;


import com.rec.stock.model.PricePointDataJpa;
import com.rec.stock.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class StockController {

    @Autowired
    StockService stockService;

    @GetMapping("/stock/refresh/{ticker}")
    public double getLatestPrice(@PathVariable String ticker)
    {
        return stockService.getStockPrice(ticker);
    }

    @GetMapping("/stock/{ticker}")
    public ResponseEntity getLatestPriceFromDB(@PathVariable String ticker)
    {

        Optional<PricePointDataJpa> op = stockService.getLPFromDB(ticker);

        if(op.isPresent())
        {
            return ResponseEntity.ok(op.get());
        }
        return ResponseEntity.noContent().build();
    }
}
