package main.java.unit04;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.CornerRadii;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;

public class LabelActivity extends Application{
    
    @Override
    public void start(Stage stage) throws Exception {
        
        BorderPane bp = new BorderPane();
        bp.setTop(makeLabel("hello world", Color.AQUAMARINE, Color.CHOCOLATE));
        bp.setCenter(makeLabel("I'm an ass man", Color.AZURE, Color.DARKGOLDENROD));
        bp.setLeft(makeLabel("Left", Color.BEIGE, Color.DARKGREEN));
        bp.setRight(makeLabel("Right", Color.BEIGE, Color.DARKGREEN));
        bp.setBottom(makeLabel("Get it in your head", Color.BEIGE, Color.DARKGREEN));

        Scene scene1 = new Scene(bp);
        stage.setTitle("Hello World");
        stage.setScene(scene1);
        stage.show();
    }

    public static Label makeLabel(String content, Color bckColor, Color textColor){
        Label label = new Label();
        label.setText(content);
        
        Font f = new Font("Serif", 20);
        label.setFont(f);
        
        label.setTextFill(textColor);

        label.setMaxWidth(Double.POSITIVE_INFINITY);
        label.setMaxHeight(Double.POSITIVE_INFINITY);

        label.setAlignment(Pos.CENTER);

        CornerRadii c = new CornerRadii(5);

        BorderStroke b = new BorderStroke(textColor, BorderStrokeStyle.DASHED, c , BorderStroke.THIN);
        label.setBorder(new Border(b));
        
        BackgroundFill bf = new BackgroundFill(bckColor, c, new Insets(5, 5, 5, 5));
        label.setBackground(new Background(bf));

        return label;
    }

    

    public static void main(String[] args) 
    {
        launch(args);
    }
}
