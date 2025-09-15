package com.example.project2.views;

import com.example.project2.controllers.customerController;
import com.example.project2.controllers.itemController;
import com.example.project2.controllers.saleController;
import com.example.project2.models.Item;
import com.example.project2.models.customer;
import com.example.project2.models.sale;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;

import static java.lang.String.valueOf;

public class saleView{
    private VBox salePage;
    private saleController sc = saleController.getInstance();
    private TextArea cartField;
    private TextArea saleField;
    private TextArea stockCheckArea;
    private TextArea customerPurchases;
    private Label total;
    public int Total;
    public ChoiceBox<String> cust;
    public ChoiceBox<String> toAddItem;
    public ChoiceBox<String> stockChoice;
    public ChoiceBox<String> custChoice;

    public saleView(saleController sc){
        customerController cc = customerController.getInstance();
        itemController ic = itemController.getInstance();

        Label title= new Label("Sales Portal");
        title.setId("title");
        Label addCPrompt = new Label("Customer");
        addCPrompt.setId("subHead");
        Label addIPrompt = new Label("Item");
        addIPrompt.setId("subHead");
        HBox H0 = new HBox(title);
        HBox H1L=new HBox(addCPrompt);
        HBox H2L = new HBox(addIPrompt);
        cust = new ChoiceBox<String>();
        cust.setValue("Customer");
        for(customer c: cc.custList) {
            cust.getItems().add(c.getName()+","+c.getID());
        }

        toAddItem = new ChoiceBox<String>();
        toAddItem.setValue("Item");
        for(Item i: ic.itemList) {
            toAddItem.getItems().add(i.getName()+","+i.getPrice());
        }

        total = new Label("Subtotal: €"+Total);
        Label sale = new Label("");
        total.setId("subHead");

        Button addItem = new Button("Add to cart");
        addItem.setOnAction(event -> {
            sc.addToCart(toAddItem.getValue());
        });
        HBox H1 = new HBox(cust);
        HBox H2 = new HBox(toAddItem);
        HBox H3 = new HBox(addItem);

        Button rmItem = new Button("Remove From Cart");
        rmItem.setOnAction(e->{
            sc.removeFromCart();
        });

        HBox H4 = new HBox(rmItem);

        Label cartHeader=new Label("Cart");
        cartHeader.setId("subHead");
        cartField = (new TextArea("Name\t\tPrice"));
        cartField.setId("textDisplay");
        cartField.setEditable(false);

        sale.setText("Sales Data");
        sale.setId("subHead");
        saleField = new TextArea("Customer ID\t\t Date\t\t Total\t\t Items");
        saleField.setId("textDisplay");
        saleField.setEditable(false);



        Button checkout = new Button("Checkout");
        checkout.setOnAction(e->{
            String[] temp = cust.getValue().split(",");
            sc.conductSale(Integer.parseInt(temp[1]));
        });
        HBox H5 = new HBox(cartHeader, sale);
        H5.setSpacing(465);
        HBox H6 = new HBox(cartField,saleField);
        HBox H7 = new HBox(total);

        Button orderByID = new Button("Order by ID");
        orderByID.setOnAction(e->{
            orderSaleByID();
            updateSaleTextArea(sc.saleList);
        });

        Button orderByDate = new Button("Order by Date");
        orderByDate.setOnAction(e->{
            orderByDate();
            updateSaleTextArea(sc.saleList);
        });

        Button orderByCustID =  new Button("Order by customer ID");
        orderByCustID.setOnAction(e->{
            orderSaleByCustID();
            updateSaleTextArea(sc.saleList);
        });
        HBox H81 = new HBox(checkout);
        HBox H82 = new HBox(orderByID,orderByDate,orderByCustID);
        HBox H8 = new HBox(H81,H82);

        Button save = new Button("Save");
        save.setOnAction(e->{
            sc.save();
        });
        Button load = new Button("Load");
        load.setOnAction(e->{
            sc.load();
            updateSaleTextArea(sc.saleList);
        });
        HBox H9 = new HBox(save,load);
        H8.setSpacing(400);
        VBox V1 = new VBox(H0,H1L,H1,H2L,H2,H3,H4,H5,H6,H7,H8,H9);

        Label stockCheckLabel = new Label("Item Balance Check");
        stockCheckLabel.setId("subHead");

        stockChoice = new ChoiceBox<String>();
        stockChoice.setValue("Item");
        for(Item i: ic.itemList) {
            stockChoice.getItems().add(i.getName());
        }
        stockChoice.setOnAction(e->{
            getStockOfItem(stockChoice.getValue());
        });
        stockCheckArea = new TextArea();
        stockCheckArea.setId("textDisplay");
        stockCheckArea.setEditable(false);


        Label customerChoice=new Label("Customer Purchases within Last Month");
        customerChoice.setId("subHead");
        HBox h0 = new HBox(stockCheckLabel,customerChoice);
        h0.setSpacing(450);

        custChoice = new ChoiceBox<String>();
        custChoice.setOnAction(e->{
            getCustPurchases(custChoice.getValue());
        });
        for(customer c: cc.custList) {
            custChoice.getItems().add(c.getName()+","+valueOf(c.getID()));
        }
        custChoice.setValue("Customer,0");
        HBox h1 = new HBox(stockChoice,custChoice);
        h1.setSpacing(410);

        customerPurchases = new TextArea();
        customerPurchases.setId("textDisplay");
        customerPurchases.setEditable(false);
        HBox h2 = new HBox(stockCheckArea,customerPurchases);


        VBox V2 = new VBox(h0,h1,h2);
        V2.setId("V2");
        salePage = new VBox(V1,V2);
    }
    public VBox getSalePage(){return salePage;}

    public void updateCartField(){
        ArrayList<Item> cartList = sc.getInstance().cartList;
        System.out.println(cartList);
        Total = saleController.getInstance().getTotal(cartList);
        total.setText(valueOf("Subtotal: €"+Total));
        cartField.clear();
        cartField.appendText("Name\t\t\tPrice");
        for(Item i: cartList){
            cartField.appendText("\n"+i.getName()+"\t\t\t\t"+i.getPrice());
        }
    }

    public void updateSaleTextArea(ArrayList<sale>sales){
        saleField.clear();
        saleField.appendText("Sale ID\t\t\tCustomer ID\t\t\tDate\t\t\tTotal\t\t\tItems");
        for(sale s:sales){
            saleField.appendText("\n"+s.getID()+"\t\t\t"+s.getCustomerID()+"\t\t\t"+s.getDate()+"\t\t\t€"+saleController.getInstance().getTotal(s.getPurchasedItems())+"\t\t\t"+s.getPurchasedItems());
        }
    }

    private void orderSaleByID(){
        sc = saleController.getInstance();
        for (int i=0;i<sc.saleList.size();i++){
            sale Sale = sc.saleList.get(i);
            for(int j=0;j<sc.saleList.size();j++) {
                sale compSale = sc.saleList.get(j);
                if((Sale.getID()>compSale.getID())&&(i<j)){
                    sc.saleList.set(i,compSale);
                    sc.saleList.set(j,Sale);
                }
            }
        }updateSaleTextArea(sc.saleList);
    }

    private void orderByDate() {
        sc = saleController.getInstance();
        for (int i = 0; i < sc.saleList.size(); i++) {
            sale Sale = sc.saleList.get(i);
            for (int j = 0; j < sc.saleList.size(); j++) {
                sale compSale = sc.saleList.get(j);
                if (Sale.getDate().after(compSale.getDate())&&(i<j)) {
                    sc.saleList.set(i, compSale);
                    sc.saleList.set(j, Sale);
                }
            }
        }updateSaleTextArea(sc.saleList);
    }

    private void orderSaleByCustID(){
        sc = saleController.getInstance();
        for (int i=0;i<sc.saleList.size();i++){
            sale Sale = sc.saleList.get(i);
            for(int j=0;j<sc.saleList.size();j++) {
                sale compSale = sc.saleList.get(j);
                if((Sale.getCustomerID()>compSale.getCustomerID())&&(i<j)){
                    sc.saleList.set(i,compSale);
                    sc.saleList.set(j,Sale);
                }
            }
        }updateSaleTextArea(sc.saleList);
    }

    private void getStockOfItem(String itemToCheck){
        int numSold = 0;
        Date today = new Date();
        for (sale s:saleController.getInstance().saleList){
            if(s.getDate().getMonth() == today.getMonth()){
                for(int i=0; i<s.getPurchasedItems().size();i++){
                    String itemInfo = s.getPurchasedItems().get(i).getName();
                    if(Objects.equals(itemToCheck, itemInfo)){
                        numSold++;
                    }
                }
            }
         }
        int stockCount=0;
        for (Item i: itemController.getInstance().itemList){
            if(Objects.equals(i.getName(), itemToCheck)){
                stockCount = i.getStock();
                }
            }stockCheckArea.setText("Item Name\t\t Stock Count\n"+
                itemToCheck+"\t\t\t\t"+stockCount+
                "\n\n"+"Number Sold in the Past Month:"+"\t"+numSold);
    }

    private void getCustPurchases(String custInfo){
        sc = saleController.getInstance();
        if (sc != null) {
            String[] temp = custInfo.split(",");
            int custID = Integer.parseInt(temp[1]);
            Date today = new Date();
            ArrayList<sale> custSales = new ArrayList<>();
            for (sale s : sc.saleList) {
                if (s.getCustomerID() == custID) {
                    custSales.add(s);
                }
            }
            customerPurchases.clear();
            customerPurchases.appendText("Sale ID\t\t\tCustomer ID\t\t\tDate\t\t\tTotal\t\t\tItems");
            for (sale S : custSales) {
                customerPurchases.appendText("\n" + S.getID() + "\t\t\t" + S.getCustomerID() + "\t\t\t" + S.getDate() + "\t\t\t€" + sc.getTotal(S.getPurchasedItems()) + "\t\t\t" + S.getPurchasedItems());
            }
        }
    }
}
