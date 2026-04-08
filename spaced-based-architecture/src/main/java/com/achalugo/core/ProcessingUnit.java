package com.achalugo.core;

import com.achalugo.dataGrid.DataGrid;
import com.achalugo.model.TradeRequest;

import java.util.UUID;

public class ProcessingUnit {

    private DataGrid dataGrid;

    public ProcessingUnit(DataGrid dataGrid) {
        this.dataGrid = dataGrid;
    }

    public void handleRequest(TradeRequest request) {

        String tradeId = UUID.randomUUID().toString();

        System.out.println(Thread.currentThread().getName() +
                " processing trade for " + request.getProduce());

        // Store in memory instead of DB
        dataGrid.store(tradeId, request);
    }

}
