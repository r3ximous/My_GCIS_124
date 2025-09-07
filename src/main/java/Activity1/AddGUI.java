package main.java.Activity1;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddGUI extends Application {

    /*
     * main method
     */
    public static void main(String[] args) 
    {
        launch(args);
    }

    private TextField num1TextField;
    private TextField num2TextField;
    private TextField resultTextField;

    @Override
    public void start(Stage primaryStage) 
    {
        primaryStage.setTitle("Adder Program");

        // Create the logo with the image
        Image logoImage = new Image("file:src/main/java/Activity1/Mt. fuji.png");
        ImageView logoImageView = new ImageView(logoImage);
        logoImageView.setFitHeight(50);
        logoImageView.setFitWidth(100);

        // Create the text fields
        num1TextField = new TextField();
        num2TextField = new TextField();
        resultTextField = new TextField();
        resultTextField.setEditable(false);

        // Create the button
        Button addButton = new Button("Add");
        addButton.setOnAction(new Addition());

        // Create the layout and add the components
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(5, 10, 10, 10));
        gridPane.setVgap(8);
        gridPane.setHgap(10);
        
        // Add the labels and text fields to the grid
        grid_field(gridPane, 0, "Number 1:", num1TextField);
        grid_field(gridPane, 1, "Number 2:", num2TextField);
        grid_field(gridPane, 2, "Result:", resultTextField);

        gridPane.add(addButton, 1, 3);
        
        // Create the main layout
        HBox logoBox = new HBox(logoImageView);
        logoBox.setPadding(new Insets(10));
        logoBox.setAlignment(Pos.TOP_RIGHT);

        VBox mainBox = new VBox(logoBox, gridPane);

        // Create the scene
        Scene scene = new Scene(mainBox);

        // Set the scene to the stage
        primaryStage.setScene(scene);

        // Show the stage
        primaryStage.show();
    }

    /*
     * This method is used to add the labels and text fields to the grid
     * 
     * @param gridPane
     * @param y - position on the vertical axis
     * @param label to be added
     * @param textField related to the label
     * 
     * @return void
     * 
     */
    public void grid_field (GridPane gridPane,int y, String label,TextField textField)
    {
        Label num1Label = new Label(label);
        gridPane.add(num1Label, 0, y);
        gridPane.add(textField, 1, y);
    }

    /*
     * This class is used to handle the addition of the numbers. function active when the button is clicked
     */
    public class Addition implements EventHandler<ActionEvent>
    {
        @Override
        public void handle(ActionEvent arg0){
            // Get the numbers from the text fields
            int num1 = Integer.parseInt(num1TextField.getText());
            int num2 = Integer.parseInt(num2TextField.getText());

            // Perform the addition
            int result = num1 + num2;

            // Display the result
            resultTextField.setText(String.valueOf(result));
        }
    }

}