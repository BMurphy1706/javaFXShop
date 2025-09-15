package com.example.project2;

import com.example.project2.controllers.mainController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import java.sql.SQLException;
import java.util.Optional;

public class  mainApp extends Application {
    mainController mc = mainController.getInstance();

    @Override
    public void start(Stage stage) {
        TabPane root = mc.mv.getTPane();
        Scene scene = new Scene(root,1920,1080);
        scene.getStylesheets().add(this.getClass().getResource("styles.css").toExternalForm());
        stage.setScene(scene);
        stage.show();

        stage.setOnCloseRequest(e ->{
            e.consume();
            Alert exitA = new Alert(Alert.AlertType.CONFIRMATION);
            exitA.setTitle("Confirm Exit");
            exitA.setHeaderText("Exit Application");
            exitA.setContentText("Do you want to save?");

            ButtonType save = new ButtonType("Save");
            ButtonType saveInstance = new ButtonType("Save Store Instance");
            ButtonType noSave = new ButtonType("Don't Save");
            ButtonType cancel = new ButtonType("Cancel");
            exitA.getButtonTypes().setAll(save,saveInstance,noSave,cancel);

            Optional<ButtonType> resultA = exitA.showAndWait();
            if(resultA.get()==save){
                mc.saveAll();
                Platform.exit();
            }else if(resultA.get()==saveInstance) {
                try {
                    mc.serialise();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }else if (resultA.get()==noSave){
                Platform.exit();
            }
        });
    }
    public static void main(String[] args){
        launch();
    }
}
