package com.example.project2.views;
import com.example.project2.controllers.mainController;
import com.example.project2.controllers.customerController;
import com.example.project2.controllers.itemController;
import com.example.project2.controllers.saleController;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.StackPane;

public class mainView{
    private Tab tab1;
    private Tab tab2;
    private Tab tab3;
    private TabPane tPane;
    private mainController mc;

    public mainView(mainController mc){
        tab1 = new Tab("Customers",new StackPane(customerController.getInstance().cv.getCustomerPage()));
        tab1.setClosable(false);

        tab2 = new Tab("Sales",new StackPane(saleController.getInstance().sv.getSalePage()));
        tab2.setClosable(false);

        tab3 = new Tab("Maintenance",new StackPane(itemController.getInstance().iv.getItemPage()));
        tab3.setClosable(false);

        this.mc = mc;
        tPane = new TabPane(tab1,tab2,tab3);
    }
    public TabPane getTPane(){return tPane;}
}
