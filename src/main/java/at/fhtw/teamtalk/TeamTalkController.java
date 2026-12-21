package at.fhtw.teamtalk;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class TeamTalkController {

    @FXML
    private TextField senderField;

    @FXML
    private TextField receiverField;

    @FXML
    private TextField messageField;

    @FXML
    private TextArea chatArea;

    @FXML
    private Label errorLabel;

    @FXML
    private void showMessage() {

        String sender = senderField.getText().trim();
        String receiver = receiverField.getText().trim();
        String text = messageField.getText().trim();

        if (sender.isEmpty() || receiver.isEmpty() || text.isEmpty()) {
            errorLabel.setText("Bitte alle Felder ausfüllen.");
            return;
        }

        ChatMessage message = new ChatMessage(sender, receiver, text);

        chatArea.appendText(message.getSender() + " an "
                + message.getReceiver() + ": "
                + message.getMessage() + "\n");

        errorLabel.setText("");
        messageField.clear();
        messageField.requestFocus();
    }
}