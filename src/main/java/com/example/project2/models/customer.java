package com.example.project2.models;//--------------------------------------------------
//	IMPORTS
//--------------------------------------------------
import java.util.ArrayList;

//--------------------------------------------------
//
//	CLASS customer
//
//--------------------------------------------------
/**
 * This is the customer class,
 * It simultates the existence of a customer of a game store.<br>
 */

public class customer extends Agent {

    //Fields
    private String fName;
    private String lName;
    private String email;

    //Constructor
    /*public customer(int ID, String fName, String lName, String email){
        super(ID);
        this.fName = fName;
        this.lName = lName;
        this.email = email;
    }*/
    private customer(int id,customerBuilder builder){
        super(id);
        this.fName=builder.fName;
        this.lName=builder.lName;
        this.email=builder.email;
    }

    public static customerBuilder cBuilder(String fName,String lName,String email){
        return new customerBuilder(fName,lName,email);
    }

    //Get Methods
    public String getName(){return this.fName + " " + this.lName;}
    public String getFName(){return this.fName;}
    public String getLName(){return this.lName;}
    public String getEmail(){return this.email;}

    //Set Methods
    public void setfName(String fName){this.fName = fName;}
    public void setlName(String lName){this.lName = lName;}
    public void setEmail(String email){this.email = email;}

    //Extra methods
    //---------------------------------------
    //	checkListForItem
    //---------------------------------------
    /**
     * This method attempts to find a customer in the custList<br>
     * @param ID - The id of the item.
     * @param itemList - The list of customers where we are looking for.
     * @return The index in custList where the customer with ID is stored.
     */
    public static int checkListForCustomer(int ID, ArrayList<customer> custList){
        int out = -1;

        Agent temp = new Agent(ID);

        int size = custList.size();
        int index = 0;

        while ((out == -1) && (index < size)){
            if(temp.getID() == (custList.get(index)).getID())
                out = index;
            else
                index++;
        }return out;
    }

    public String toString(){
        String out ="";
        out = (""+ this.getID()+" "+this.getName()+" "+this.getEmail()+"\n");
        return out;
    }
public static class customerBuilder{
    private String fName;
    private String lName;
    private String email;

    public customerBuilder(String fName, String lName, String email){
        this.fName=fName;
        this.lName=lName;
        this.email=email;
    }
    public customer build(int id){
        return new customer(id,this);
    }
    }
}


