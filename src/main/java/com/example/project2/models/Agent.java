package com.example.project2.models;//--------------------------------------------------
import java.io.*;
//
//	CLASS Agent
//
//--------------------------------------------------
/**
 * This is the game class,
 * It represents instances of unique entities.<br>
 */
public class Agent implements Serializable{

    //Fields
    private static final long serialVersionUID = 1;
    private int ID;

    //Constructor
    public Agent(int ID){
        this.ID = ID;
    }

    //Get Method

    public final int getID() {
        return ID;
    }

    //Set Method

    public void setID(int _ID) {
        this.ID = _ID;
    }
}