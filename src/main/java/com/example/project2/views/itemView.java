package com.example.project2.views;
import com.example.project2.controllers.itemController;
import com.example.project2.models.Item;
import com.example.project2.models.storeInstance;
import com.example.project2.threads.loadThread;
import com.example.project2.threads.saveThread;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class itemView{
    private VBox itemPage;
    private itemController ic;
    private TextArea info;

    public itemView(itemController ic){
        //view items
        Label viewTitle = new Label("Maintenance") ;
        viewTitle.setId("title");
        info = new TextArea("ID \t\t Name \t\t Type \t\t Price \t\t Stock");
        info.setEditable(false);
        //add
        Label subHead = new Label("Add / Remove items");
        subHead.setId("subHead");
        TextField name = new TextField();
        name.setPromptText("Please enter name");
        TextField price = new TextField();
        price.setPromptText("Please enter price");
        TextField stock = new TextField();
        stock .setPromptText("Please enter stock");

        ToggleGroup group = new ToggleGroup();
        RadioButton isSystem = new RadioButton("Is Games System");
        isSystem.setToggleGroup(group);
        RadioButton isGame = new RadioButton("Is Game");
        isGame.setToggleGroup(group);
        RadioButton isController = new RadioButton("Is Controller");
        isController.setToggleGroup(group);
        isSystem.setSelected(true);

        //rm
        TextField id = new TextField();
        id.setPromptText("Enter ID of item to be removed");

        Button add = new Button("Add item");
        add.setOnAction(e->{
            String Name = name.getText();
            String type="";
            int Price = Integer.parseInt(price.getText());
            int Stock = Integer.parseInt(stock.getText());
            if(isSystem.isSelected()){type = "System";}
            else if(isGame.isSelected()){type = "Game";}
            else if(isController.isSelected()){type = "Controller";}
            ic.addItem(Name,type,Price,Stock);
            updateInfo();
        });

        Button rm = new Button("Remove item");
        rm.setOnAction(e->{
            int ID = Integer.parseInt(id.getText());
            ic.removeItem(ID);
            updateInfo();
        });

        Label slTitle = new Label("Save / Load");

        Label status = new Label();
        //sv
        Button sv = new Button("Save");
        sv.setOnAction(e->{
            ic.save();
            status.setText("Data saved");
            updateInfo();
        });

        Button ld = new Button("Load");
        ld.setOnAction(e->{
            ic.load();
            status.setText("Data loaded");
            updateInfo();
        });

        Button svInstance = new Button("Save store instance");
        svInstance.setOnAction(e->{
            saveThread s = new saveThread();
            s.start();
        });

        Button ldInstance = new Button("Load store instance");
        ldInstance.setOnAction(e->{
            loadThread l = new loadThread();
            l.start();
        });

        HBox h0 = new HBox(viewTitle);
        HBox h1 = new HBox(info);
        HBox h2 = new HBox(subHead);
        HBox h3 = new HBox(name,id);
        HBox h4 = new HBox(isSystem,isGame,isController);
        HBox h5 = new HBox(price);
        HBox h6 = new HBox(stock);
        HBox h7 = new HBox(add,rm);
        HBox h8 = new HBox(slTitle);
        HBox h9 = new HBox(sv,ld);
        HBox h10 = new HBox(status);
        HBox h11 = new HBox(svInstance,ldInstance);
        itemPage = new VBox(h0,h1,h2,h3,h4,h5,h6,h7,h8,h9,h10,h11);
    }

    public VBox getItemPage(){
        return itemPage;
    }

    public void updateInfo(){
        info.clear();
        info.appendText("ID \t\t Name \t\t Type \t\t Price \t\t Stock");
        for (Item i:itemController.getInstance().itemList){
            info.appendText("\n"+i.getID()+"\t\t "+i.getName()+"\t\t "+i.getType()+"\t\t "+i.getPrice()+"\t\t "+i.getStock());
        }
    }
}
