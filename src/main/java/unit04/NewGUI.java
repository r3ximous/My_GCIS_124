package main.java.unit04;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import static main.java.unit04.LabelActivity.makeLabel;
import javafx.scene.paint.Color;
import javafx.event.ActionEvent; // Import the ActionEvent class
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class NewGUI extends Application{
    
    private Label label;
    private TextField nameField;
    private String sentence;

    @Override
    public void start(Stage stage) throws Exception {
        sentence = "Your name is ";
        label = makeLabel(sentence, Color.WHITE, Color.BLACK);
        Button updateBtn = new Button();
        Button clearBtn = new Button();
        nameField = new TextField();

        label.setText("Your name is ");

        updateBtn.setMaxWidth(Double.MAX_VALUE);
        updateBtn.setText("Update Name Tag");
        updateBtn.setOnAction(new Updater());
        
        clearBtn.setMaxWidth(Double.MAX_VALUE);
        clearBtn.setText("Claer");
        clearBtn.setOnAction(new clear());
        
        nameField.setText("Enter your name: ");
        nameField.setMaxWidth(Double.MAX_VALUE);

        Image img = new Image("file:/Users/Alligator/Desktop/files/AI pictures/DALL·E 2023-01-31 09.12.36 - donkey kong diving head down through a tropical region in space .png");
        ImageView iv = new ImageView(img);

        VBox vb = new VBox();
        vb.getChildren().addAll(label,nameField,updateBtn,clearBtn,iv);

        Scene s = new Scene(vb);
        stage.setScene(s);
        stage.show();
    }

    public class Updater implements EventHandler<ActionEvent>
    {
        @Override
        public void handle(ActionEvent arg0){
            label.setText( sentence + nameField.getText());
        }
    }

    public class clear implements EventHandler<ActionEvent>
    {
        @Override
        public void handle(ActionEvent arg0){
            label.setText(sentence + "");
            nameField.setText("");
        }
    }

    public static void main(String[] args)
    {
        launch(args);
    }

}
