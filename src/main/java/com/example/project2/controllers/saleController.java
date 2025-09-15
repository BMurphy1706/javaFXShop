package com.example.project2.controllers;
import com.example.project2.models.Item;
import com.example.project2.models.sale;
import com.example.project2.views.saleView;

import java.io.*;
import java.util.ArrayList;

public class saleController{
    public ArrayList<sale> saleList;
    public ArrayList<Item> cartList;
    public saleView sv;
    private static final saleController instance = new saleController();
    private int nextID;
    private static final String DBPath="src/main/resources/com/example/project2/DBs/sales.ser";

    private saleController(){
        this.saleList = new ArrayList<>();
        this.cartList = new ArrayList<>();
        this.sv = new saleView(this);
        this.nextID=1;
    }

    public void load(){
        try {
            FileInputStream fileIS = new FileInputStream(DBPath);
            ObjectInputStream objectIS = new ObjectInputStream(fileIS);
            ArrayList<sale> tempList = new ArrayList<>((ArrayList<sale>)objectIS.readObject());
            saleList = tempList;
        } catch (Exception e) {
            System.out.println("An error has occurred loading sales");
        }
        for(sale s: saleList){
            if(s.getID()>=nextID){
                nextID = s.getID()+1;
            }
        }sv.updateSaleTextArea(saleList);
    }

    public void save(){
        try{
            FileOutputStream fileOS = new FileOutputStream(DBPath);
            ObjectOutputStream objectOS = new ObjectOutputStream(fileOS);
            objectOS.writeObject(saleList);
            objectOS.close();
            fileOS.close();
        }catch (Exception e){
            System.out.println("An error has occurred saving the sales data");
        }
    }

    private void updateNextID(){
        nextID++;
    }

    public void addToCart(String itemString){
        String temp[] = itemString.split(",");
        int i = Item.checkListForItem(temp[0],itemController.getInstance().itemList);
        if(i!=-1) {
            cartList.add(itemController.getInstance().itemList.get(i));
            sv.updateCartField();
        }else{
            System.out.println("The item you are attempting to add does not exist within the system");
        }
        System.out.println(cartList);
    }

    public void removeFromCart(){
        cartList.removeLast();
        sv.updateCartField();
    }

    public void conductSale(int customerID){
        sale toAdd = new sale(nextID,customerID,cartList);
        saleList.add(toAdd);
        updateNextID();
        sv.updateSaleTextArea(saleList);
    }

    public int getTotal(ArrayList<Item> purchasedItems){
        int total=0;
        for(int i=0;i< purchasedItems.size();i++){
            total+=purchasedItems.get(i).getPrice();
        }return total;
    }

    public ArrayList<sale> getSaleList(){return saleList;}

    public static saleController getInstance(){
        return instance;
    }
}
