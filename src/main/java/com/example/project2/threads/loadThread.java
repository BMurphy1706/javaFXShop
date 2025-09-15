package com.example.project2.threads;
import com.example.project2.models.storeInstance;

public class loadThread extends Thread{
    private storeInstance sI;

    public loadThread(){
        sI = new storeInstance();
    }
    @Override
    public void run() {
        sI.loadInstance();
    }
}
