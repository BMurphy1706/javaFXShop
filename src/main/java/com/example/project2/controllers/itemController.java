package com.example.project2.controllers;
import com.example.project2.models.Item;
import com.example.project2.views.itemView;

import java.io.*;
import java.util.ArrayList;

public class itemController{
    public ArrayList<Item> itemList;
    public itemView iv;
    private static final itemController instance = new itemController();
    private int nextID;
    private static final String DBPath="src/main/resources/com/example/project2/DBs/items.ser";

    private itemController(){
        this.itemList=new ArrayList<>();
        this.iv = new itemView(this);
        nextID = 1;
    }

    public void load(){
        try {
            itemList.clear();
            FileInputStream fileInS = new FileInputStream(DBPath);
            ObjectInputStream objectIS = new ObjectInputStream(fileInS);
            ArrayList<Item> tempList = new ArrayList<>((ArrayList<Item>)objectIS.readObject());
            itemList = tempList;
            iv.updateInfo();
        } catch (Exception e) {
            System.out.println("An error has occurred loading the items");
        }
        for(Item i: itemList){
            if(i.getID()>=nextID){
                nextID = i.getID()+1;
            }
        }updateOptions();
    }

    public void save() {
        try {
            //Item[] items;
            FileOutputStream fileOutS = new FileOutputStream(DBPath);
            ObjectOutputStream objectOutS = new ObjectOutputStream(fileOutS);
            objectOutS.writeObject(itemList);
            objectOutS.close();
            fileOutS.close();
        } catch (Exception e) {
            System.out.println("An error has occurred saving the items");
        }
    }

    private void updateNextID(){
        int i=1;
        while(i<itemList.size()){
            int j= Item.checkListForItem(i,itemList);
            if(j==-1){
                nextID=i;
                break;
            }i++;
        }if(i>itemList.size()){
            nextID=i;
        }
    }

    public void addItem(String name, String type, int price, int stock){
        Item toAdd = new Item(nextID,name,type,price,stock);
        itemList.add(toAdd);
        updateNextID();
        updateOptions();
        iv.updateInfo();
    }

    public void removeItem(int ID){
        int i = Item.checkListForItem(ID,itemList);
        if (i == -1){
            System.out.println("The item was not in the database before removal");
        }else{
            itemList.remove(i);
            updateNextID();
        }updateOptions();
    }

    private void updateOptions(){
        saleController.getInstance().sv.toAddItem.getItems().clear();
        saleController.getInstance().sv.stockChoice.getItems().clear();
        for (Item i : itemList) {
            saleController.getInstance().sv.toAddItem.getItems().add(i.getName() + "," + i.getPrice());
            saleController.getInstance().sv.stockChoice.getItems().add(i.getName());
        }
    }

    public ArrayList<Item> getItemList(){return itemList;}

    public static itemController getInstance(){
        return instance;
    }
}
