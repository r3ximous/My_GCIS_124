package main.java.side;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Act extends Application{
    
    @Override
    public void start(Stage primaryStage) 
     { 
        primaryStage.setTitle("JavaFX Welcome"); 
        VBox vbox= new VBox(); 
        HBox hbox = new HBox(); 
        hbox.setAlignment(Pos.CENTER); 
        vbox.setAlignment(Pos.CENTER);  
        
        Label userName = new Label("User Name:");  
        TextField userTextField = new TextField();  
        Label pw = new Label("Password:");  
        PasswordField pwBox = new PasswordField();  
        Button btn = new Button("Sign in");  
        
        //adding controls in Horizontal Box hbox 
        hbox.getChildren().addAll(userName,userTextField,pw,pwBox); 
        //adding controls in Vertical Box vbox 
        vbox.getChildren().addAll(hbox, btn); 
        Scene scene= new Scene(vbox, 300, 275);  
        primaryStage.setScene(scene); 
        primaryStage.show(); 
    } 

    public static void main(String[] args) 
    { 
        launch(args);
    }
}

