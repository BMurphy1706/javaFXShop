package com.example.project2.models;//--------------------------------------------------
//	IMPORTS
//--------------------------------------------------
import java.util.ArrayList;
import java.util.Objects;

//--------------------------------------------------
//
//	CLASS customer
//
//--------------------------------------------------
/**
 * This is the item class,
 * It simultates the existence of a items in a game store.<br>
 */
public class Item extends Agent{
    //Fields
    private String name;
    private String type;
    private int price;
    private int stock;

    //Constructor
    public Item(int ID, String name, String type, int price, int stock){
        super(ID);
        this.name = name;
        this.type = type;
        this.price = price;
        this.stock = stock;
    }

    //Get Methods
    public String getName(){return this.name;}
    public String getType(){return this.type;}
    public int getPrice(){return this.price;}
    public int getStock(){return this.stock;}

    //Set Methods
    public void setName(String name){this.name = name;}
    public void setType(String type){this.type = type;}
    public void setPrice(int price){this.price = price;}
    public void setStock(int stock){this.stock = stock;}

    //Extra Methods
    //---------------------------------------
    //	checkListForItem
    //---------------------------------------
    /**
     * This method attempts to find an item in the itemsList<br>
     * @param ID - The id of the item.
     * @param itemList - The list of items where we are looking for.
     * @return The index in itemList where the item with ID is stored.
     */
    public static int checkListForItem(int ID, ArrayList<Item> itemList){
        int out = -1;
        Agent temp = new Agent(ID);
        int size = itemList.size();
        int index = 0;
        while ((out == -1) && (index < size)){
            if(temp.getID() == (itemList.get(index)).getID())
                out = index;
            else
                index++;
        }return out;
    }

    public static int checkListForItem(String name, ArrayList<Item> itemList){
        int out = -1;
        Item temp = new Item(9999, name, "type",0,0);
        int size = itemList.size();
        int index = 0;
        while ((out == -1) && (index < size)){
            if(Objects.equals(temp.getName(), (itemList.get(index)).getName()))
                out = index;
            else
                index++;
        }return out;
    }

    public String toString(){
        return this.getName();
    }

    public String itemToString(){
        String out="";
        out = (""+this.getID()+" "+this.getName()+" "+this.getType()+" "+this.getPrice()+" "+this.getStock()+"\n");
        return out;
    }
}
    
