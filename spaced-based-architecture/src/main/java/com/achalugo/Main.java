package com.achalugo;

import com.achalugo.core.LoadBalancer;
import com.achalugo.core.ProcessingUnit;
import com.achalugo.dataGrid.DataGrid;
import com.achalugo.model.TradeRequest;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        DataGrid dataGrid = new DataGrid();


        ProcessingUnit unit1 = new ProcessingUnit(dataGrid);
        ProcessingUnit unit2 = new ProcessingUnit(dataGrid);
        ProcessingUnit unit3 = new ProcessingUnit(dataGrid);

        LoadBalancer loadBalancer =
                new LoadBalancer(Arrays.asList(unit1, unit2, unit3));


        for (int i = 0; i < 20; i++) {
            TradeRequest request =
                    new TradeRequest("user" + i, "Maize", 10 + i);

            new Thread(() -> loadBalancer.route(request)).start();
        }
    }
}




