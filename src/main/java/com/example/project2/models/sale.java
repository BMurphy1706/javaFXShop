package com.example.project2.models;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class sale extends Agent{
    private int customerID;
    private Date date;
    private ArrayList<Item> purchasedItems;

    public sale(int ID, int custID, ArrayList<Item> _purchasedItems) {
        super(ID);
        this.customerID = custID;
        this.date = new Date();
        this.purchasedItems = _purchasedItems;
    }

    public int getCustomerID(){return customerID;}
    public Date getDate(){return this.date;}
    public ArrayList<Item> getPurchasedItems(){return this.purchasedItems;}

    public String formatDate(){
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
        return formatter.format(this.date);
    }

    public String showPurchasedItems(){
        String items="";
        for(int i=0; i<purchasedItems.size();i++){
            if((i!=0) && (i!=purchasedItems.size())){
                items+=", "; //TODO FIX THIS AS ITS ADDING A , AT THE START OF STRING!
            }
            items+= purchasedItems.get(i);
        }return items;
    }

    public static int checkListForSale(int ID, ArrayList<sale> saleList){
        int out = -1;
        Agent temp = new Agent(ID);
        int size = saleList.size();
        int index = 0;
        while ((out == -1) && (index < size)){
            if(temp.getID() == (saleList.get(index)).getID())
                out = index;
            else
                index++;
        }return out;
    }
}
