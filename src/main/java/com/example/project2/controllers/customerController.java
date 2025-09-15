package com.example.project2.controllers;
import com.example.project2.models.dbConnection;
import com.example.project2.models.customer;
import com.example.project2.models.customerDAO;
import com.example.project2.views.customerView;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;

public class customerController implements Serializable {
    public ArrayList<customer> custList;
    private ArrayList<customer> toAdd;
    private ArrayList<customer> toRemove;
    public customerView cv;
    private static final customerController instance = new customerController();
    private int nextID;
    private static final String DBPath="src/main/resources/com/example/project2/DBs/customers.ser";

    private customerController(){
        this.custList = new ArrayList<>();
        this.cv = new customerView(this);
        nextID=1;
        toAdd = new ArrayList<>();
        toRemove = new ArrayList<>();
    }

    public void deserialise(){
        if(!(custList.isEmpty())){
            custList.clear();
        }
        try{
            FileInputStream fileIS = new FileInputStream(DBPath);
            ObjectInputStream objectIS = new ObjectInputStream(fileIS);
            ArrayList<customer> tempList = new ArrayList<>((ArrayList<customer>)objectIS.readObject());
            custList = tempList;
            cv.updateInfo();
        }catch (Exception e){
            System.out.println("An error has occurred loading customers");
        }for (customer c: custList){
            if(c.getID()>=nextID){
                nextID=c.getID()+1;
            }
        }updateOptions();
    }

    public void load(){
        try{
            Connection con = dbConnection.getInstance();
            System.out.println("DB connection was successful");
            Statement st = con.createStatement();
            String query ="SELECT * FROM customers";
            ResultSet res = st.executeQuery(query);
            while(res.next()){
                int id = res.getInt(1);
                String fName = res.getString(2);
                String lName = res.getString(3);
                String email = res.getString(4);
                customer toAddC = customer.cBuilder(fName,lName,email).build(id);
                int alreadyExists = customer.checkListForCustomer(id,custList);
                if (alreadyExists==-1){
                    custList.add(toAddC);
                }
                cv.updateInfo();
            }
            res.close();
            st.close();
            updateOptions();
            updateNextID();
        } catch (SQLException e) {
            throw new RuntimeException("Customer loading error\n"+e);
        }
    }

    public void serialise() {
        //Save to TXT
        try{
            FileOutputStream fileOS = new FileOutputStream(DBPath);
            ObjectOutputStream objectOS = new ObjectOutputStream(fileOS);
            objectOS.writeObject(custList);
            objectOS.close();
            fileOS.close();
        }catch (Exception e){
            System.out.println("An error has occurred saving customers");
        }
    }
    public void save(){
        //Save to JDBC
        try{
        Connection con = dbConnection.getInstance();
        System.out.println("DB connection was successful");
        Statement st = con.createStatement();
        String query="CREATE TABLE IF NOT EXISTS main.customers (id int(8) PRIMARY KEY UNIQUE,fName varChar(25),lName varChar(25), email varchar(30))";
        st.execute(query);
        customerDAO cDAO = new customerDAO();
        for(customer r:toRemove){
            cDAO.remove(r);
        }toRemove.clear();
        for (customer c:toAdd){
            cDAO.add(c);
            }toAdd.clear();
        }catch (SQLException e){
            System.out.println(e);
            throw new RuntimeException("DB save error");
        }
    }

    private void updateNextID(){
        int i=1;
        while(i<=custList.size()){
            int j=customer.checkListForCustomer(i,custList);
            if(j==-1){
                nextID=i;
                break;
            }i++;
        }if(i>custList.size()){
            nextID=i;
        }
    }

    public void addCust(String fName, String lName, String email){
        //customer toAdd = new customer(nextID,fName,lName,email);
        customer toAddC = customer.cBuilder(fName,lName,email).build(nextID);
        toAdd.add(toAddC);
        custList.add(toAddC);
        updateNextID();
        cv.updateInfo();
        updateOptions();
    }

    public void removeCust(int ID){
        int i = customer.checkListForCustomer(ID,custList);
        if(i==-1){
            System.out.println("The customer is not in the database before removal");
        }else{
            toRemove.add(custList.get(i));
            custList.remove(i);
            updateNextID();
            cv.updateInfo();
            updateOptions();
        }
    }

    private void updateOptions(){
        saleController.getInstance().sv.custChoice.getItems().clear();
        saleController.getInstance().sv.cust.getItems().clear();
        for(customer c:custList){
            saleController.getInstance().sv.cust.getItems().add(c.getName() +","+c.getID());
            saleController.getInstance().sv.custChoice.getItems().add(c.getName()+","+c.getID());
        }
    }
    public ArrayList<customer> getCustList(){return custList;}
    /*
    public ArrayList<customer> getToAdd(){return toAdd;}
    public ArrayList<customer> getToRemove(){return toRemove;}
    public void setToAdd(ArrayList<customer> l){this.toAdd = l;}
    public void setToRemove(ArrayList<customer> l){this.toRemove = l;}*/

    public static customerController getInstance(){
        return instance;
    }
}