module at.fhtw.teamtalk {
    requires javafx.controls;
    requires javafx.fxml;


    opens at.fhtw.teamtalk to javafx.fxml;
    exports at.fhtw.teamtalk;
}