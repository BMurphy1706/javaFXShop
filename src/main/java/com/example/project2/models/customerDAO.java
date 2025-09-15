package com.example.project2.models;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class customerDAO implements DAO<customer>{
    @Override
    public void add(customer c) {
        try{
            Connection con = dbConnection.getInstance();
            Statement st = con.createStatement();
                var query="INSERT INTO customers(id,fName,lName,email) VALUES("+c.getID()+",'"+c.getFName()+"','"+c.getLName()+"',"+"'"+c.getEmail()+"')";
                st.execute(query);
        }catch (SQLException e){
            System.out.println(e);
            throw new RuntimeException("DB save error");
        }
    }
    public void remove(customer c){
        try {
            Connection con = dbConnection.getInstance();
            Statement st = con.createStatement();
            var query = "DELETE FROM customers WHERE id="+c.getID()+";";
            st.execute(query);
        }catch (SQLException e){
            System.out.println(e);
            throw new RuntimeException("DB remove error");
        }
    }
}
