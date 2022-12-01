package hellofx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.List;

public class PrimaryController {

    public TextField nameText;
    public TextField artistText;
    public TextField userText;
    public TextField urlText;
    public TextField tagsText;

    public TextField getNameText() {
        return nameText;
    }

    public void setNameText(TextField nameText) {
        this.nameText = nameText;
    }

    public TextField getArtistText() {
        return artistText;
    }

    public void setArtistText(TextField artistText) {
        this.artistText = artistText;
    }

    public TextField getUserText() {
        return userText;
    }

    public void setUserText(TextField userText) {
        this.userText = userText;
    }

    public TextField getUrlText() {
        return urlText;
    }

    public void setUrlText(TextField urlText) {
        this.urlText = urlText;
    }

    public TextField getTagsText() {
        return tagsText;
    }

    public void setTagsText(TextField tagsText) {
        this.tagsText = tagsText;
    }

    @FXML
    Label greeting;

    Songs song = new Songs();

    @FXML
    void doGreeting(ActionEvent event) {
        song.setName(this.getNameText().getText());
        song.setArtist(this.getArtistText().getText());
        song.setUser(this.getUserText().getText());
        song.setUrl(this.getUrlText().getText());
        song.setTags(this.getTagsText().getText());


        String message = song.toString();
        greeting.setText(message);
        this.artistText.setText("");
        this.nameText.setText("");
        this.artistText.setText("");
        this.userText.setText("");
        this.urlText.setText("");
        this.tagsText.setText("");
    }



}

