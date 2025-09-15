package com.example.project2.controllers;
import com.example.project2.threads.loadThread;
import com.example.project2.threads.saveThread;
import com.example.project2.views.mainView;
import java.sql.SQLException;

public class mainController {
    public mainView mv;
    public customerController cc;
    public itemController ic;
    public saleController sc;
    private static final mainController instance = new mainController();

    private mainController() {
        this.cc = customerController.getInstance();
        this.ic = itemController.getInstance();
        this.sc = saleController.getInstance();
        this.mv = new mainView(this);
        loadAll();
    }

    public void loadAll(){
        cc.load();
        ic.load();
        sc.load();
    }

    public void saveAll(){
        cc.save();
        ic.save();
        sc.save();
    }

    public void deserialise() {
        loadThread l = new loadThread();
        l.start();
    }

    public void serialise() throws SQLException {
        saveThread s = new saveThread();
        s.start();
        }

    public static mainController getInstance(){
        return instance;
    }
}
