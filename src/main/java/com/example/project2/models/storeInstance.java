package com.example.project2.models;

import com.example.project2.controllers.customerController;
import com.example.project2.controllers.itemController;
import com.example.project2.controllers.saleController;

import java.io.Serializable;
import java.util.ArrayList;

public class storeInstance implements Serializable {
    ArrayList<customer> customers;
    ArrayList<Item> items;
    ArrayList<sale> sales;

    public storeInstance(){
        this.customers = customerController.getInstance().getCustList();
        this.items = itemController.getInstance().getItemList();
        this.sales = saleController.getInstance().getSaleList();
    }

    public void saveInstance(){
        customerController.getInstance().serialise();
        itemController.getInstance().save();
        saleController.getInstance().save();
    }

    public void loadInstance(){
        customerController.getInstance().deserialise();
        itemController.getInstance().load();
        saleController.getInstance().load();
    }
}
