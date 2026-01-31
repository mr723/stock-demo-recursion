package com.rec.stock.model;

import lombok.Data;

import java.util.List;

@Data
public class StockResponse {

    private String ticker;
    private PricePoint price_data;


}
