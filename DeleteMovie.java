package com.example.dsfirstproj;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class DeleteMovie {

private VBox vbox;
private Label label;
private TextField tf;
private Button DeleteButton;

    public VBox getVbox() {
        return vbox;
    }

    public void setVbox(VBox vbox) {
        this.vbox = vbox;
    }

    public Label getLabel() {
        return label;
    }

    public void setLabel(Label label) {
        this.label = label;
    }

    public TextField getTf() {
        return tf;
    }

    public void setTf(TextField tf) {
        this.tf = tf;
    }

    public Button getDeleteButton() {
        return DeleteButton ;
    }



    public DeleteMovie() {
        vbox = new VBox();
        label = new Label("Enter movie ID");
        tf = new TextField();
        DeleteButton = new Button("Delete");
        vbox.getChildren().addAll(label, tf , DeleteButton);
        vbox.setSpacing(10);

        DeleteButton.setOnAction(e -> {
            for(int i =0 ; i<Driver.list.size(); i++){
                if (Driver.list instanceof Movie){
                Movie theMovie = (Movie) Driver.list.get(i);
                if(tf.getText().equals(theMovie.getID())){
                    Movie.myList.remove(theMovie);
                    Driver.list.remove(theMovie);
                    break;
                }
                }
            }
        });
    }
}
