package main.java.unit04;

//import static main.java.unit04.LabelActivity.makeLabel;

//import javafx.scene.Scene;
import javafx.scene.control.Button;
//import javafx.scene.control.Label;
//import javafx.scene.control.TextField;
//import javafx.scene.image.Image;
//import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
//import javafx.scene.paint.Color;
import javafx.stage.Stage;
//import main.java.unit04.NewGUI.Updater;
//import main.java.unit04.NewGUI.clear;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.scene.Scene;

public class PacMan extends Application{
    
    private Button start;
    private Button chomp;
    private Button eat;
    private Button stop;

    private MediaPlayer player;
    
    @Override
    public void start(Stage stage) throws Exception {
        start = makeButton("Start");
        chomp = makeButton("Chomp");
        eat = makeButton("Eat");
        stop = makeButton("Stop");

        start.setOnAction(new playsound());

        VBox vb = new VBox();
        vb.getChildren().addAll(start, chomp, eat, stop);

        Scene s = new Scene(vb);
        stage.setScene(s);
        stage.show();

    }
    
    public static Button makeButton(String content){
        Button button = new Button();
        button.setText(content);
        button.setMaxWidth(Double.MAX_VALUE);

        return button;
    }

    public class playsound implements EventHandler<ActionEvent> 
    {
        @Override
        public void handle(ActionEvent arg0){
            //play sound
            String path = "src/main/java/unit04/pacman_chomp.wav";
            Media media = new Media(new File(path).toURI().toString());
            player = new MediaPlayer(media);
            player.play();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
