package com.rec.stock.service;


import com.rec.stock.model.PricePoint;
import com.rec.stock.model.PricePointDataJpa;
import com.rec.stock.model.StockResponse;
import com.rec.stock.repository.StockJpaRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    StockJpaRespository stockJpaRespository;
    private String url="https://c4rm9elh30.execute-api.us-east-1.amazonaws.com/default/cachedPriceData";

    public double getStockPrice(String ticker)
    {
        String url2= url+"?ticker="+ticker;

        StockResponse stockResponse=restTemplate.getForObject(url2, StockResponse.class);

        PricePoint pricePoint= stockResponse.getPrice_data();

       // pricePoint.sort(Comparator.comparing(PricePoint::getTimestamp));

        List<Double> closePricePoint = pricePoint.getClose();

        saveStocksData(ticker,pricePoint);
        return closePricePoint.get(closePricePoint.size()-1);


    }

    public void refreshStockPrice(String ticker)
    {

    }

    public void saveStocksData(String ticker,PricePoint pricePoint)
    {

        PricePointDataJpa pricePointDataJpa;
        for(int i=0;i<20;i++)
        {
            pricePointDataJpa = new PricePointDataJpa();

           pricePointDataJpa.setTicker(ticker);
           pricePointDataJpa.setVolume(pricePoint.getVolume().get(i));
            pricePointDataJpa.setClose(pricePoint.getClose().get(i));
            pricePointDataJpa.setOpen(pricePoint.getOpen().get(i));
            pricePointDataJpa.setTimestamp(pricePoint.getTimestamp().get(i));

            stockJpaRespository.save(pricePointDataJpa);
        }

    }

    public Optional<PricePointDataJpa> getLPFromDB(String ticker)
    {
        Optional<PricePointDataJpa> op = stockJpaRespository.findFirstByTickerIgnoreCaseOrderByTimestampDesc(ticker);
        return op;
    }

}
