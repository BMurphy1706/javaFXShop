package com.example.project2.threads;
import com.example.project2.models.storeInstance;

import java.sql.SQLException;

public class saveThread extends Thread{
    private storeInstance sI;

    public saveThread(){
        sI = new storeInstance();
    }
    @Override
    public void run() {
        sI.saveInstance();
    }
}
