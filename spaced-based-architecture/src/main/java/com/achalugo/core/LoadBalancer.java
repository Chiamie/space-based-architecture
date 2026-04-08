package com.achalugo.core;

import com.achalugo.model.TradeRequest;

import java.util.List;
import java.util.Random;

public class LoadBalancer {

    private List<ProcessingUnit> processingUnits;
    private Random random = new Random();

    public LoadBalancer(List<ProcessingUnit> processingUnits) {
        this.processingUnits = processingUnits;
    }

    public void route(TradeRequest request) {
        int index = random.nextInt(processingUnits.size());
        ProcessingUnit unit = processingUnits.get(index);

        unit.handleRequest(request);
    }

}
