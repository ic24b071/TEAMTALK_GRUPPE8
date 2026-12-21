package at.fhtw.teamtalk;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TeamTalkApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TeamTalkApp.class.getResource("teamtalk-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 560, 380);
        stage.setTitle("TeamTalk");
        stage.setScene(scene);
        stage.show();
    }
}
