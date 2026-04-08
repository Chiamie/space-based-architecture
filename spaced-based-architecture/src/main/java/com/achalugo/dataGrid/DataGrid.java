package com.achalugo.dataGrid;

import com.achalugo.model.TradeRequest;

import java.util.concurrent.ConcurrentHashMap;

public class DataGrid {

    private ConcurrentHashMap<String, TradeRequest> trades = new ConcurrentHashMap<>();

    public void store(String key, TradeRequest request) {
        trades.put(key, request);
    }

    public TradeRequest retrieve(String key) {
        return trades.get(key);
    }

    public int size() {
        return trades.size();
    }

}
