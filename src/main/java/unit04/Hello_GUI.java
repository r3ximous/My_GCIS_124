package main.java.unit04;

import javafx.application.Application;
import javafx.stage.Stage;

public class Hello_GUI extends Application{
    @Override
    public void start(Stage Stage) throws Exception{
        Stage.setTitle("Hello World");
        Stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
