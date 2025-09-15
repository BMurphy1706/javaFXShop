package com.example.project2.views;
import com.example.project2.controllers.customerController;
import com.example.project2.models.customer;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.SQLException;

import static java.lang.String.valueOf;

public class customerView {
    private VBox customerPage;
    private customerController cc;
    private TextArea info;

    public customerView(customerController cc){
        //View customers
        Label viewTitle = new Label("Customer Information");
        viewTitle.setId("title");
        info = new TextArea("ID\t\t fName\t\t lName\t\t Email");
        info.setEditable(false);

        //add/rm
        Label subHead = new Label("Add / Remove customers");
        subHead.setId("subHead");
        //add
        TextField fName = new TextField();
        fName.setPromptText("Please enter first name");
        TextField lName = new TextField();
        lName.setPromptText("Pleas enter last name");
        TextField email = new TextField();
        email.setPromptText("Please enter email");
        //rm
        TextField id = new TextField();
        id.setPromptText("Please enter id of customer to be removed");

        Button add = new Button("Add customer");
        add.setOnAction(e->{
            String FName = fName.getText();
            String LName = lName.getText();
            String Email = email.getText();
            cc.addCust(FName,LName,Email);
        });

        Button rm = new Button("Remove customer");
        rm.setOnAction(e-> {
            int ID = Integer.parseInt(id.getText());
            cc.removeCust(ID);
        });

        //sv/ld
        Label slTitle = new Label("Save / Load");
        slTitle.setId("subHead");
        Label status = new Label();

        Button sv = new Button("Save");
        sv.setOnAction(e-> {
            cc.save();
            status.setText("Data saved");
        });

        Button ld = new Button("Load");
        ld.setOnAction(e->{
            cc.load();
            status.setText("Data loaded");
        });

        HBox h0 = new HBox(viewTitle);
        HBox h1 = new HBox(info);
        HBox h2 = new HBox(subHead);
        HBox h3 = new HBox(fName,id);
        HBox h4 = new HBox(lName);
        HBox h5 = new HBox(email);
        HBox h6 = new HBox(add,rm);
        HBox h7 = new HBox(slTitle);
        HBox h8 = new HBox(sv,ld);
        HBox h9 = new HBox(status);
        customerPage = new VBox(h0,h1,h2,h3,h4,h5,h6,h7,h8,h9);
    }

    public VBox getCustomerPage(){
        return customerPage;
    }

    public void updateInfo(){
        info.clear();
        info.appendText("ID\t\t fName\t\t lName\t\t Email");
        for (customer usr:customerController.getInstance().custList){
            info.appendText("\n"+valueOf(usr.getID())+"\t\t "+usr.getFName()+"\t\t "+usr.getLName()+"\t\t "+usr.getEmail());
        }
    }
}
