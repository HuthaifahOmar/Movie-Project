package com.example.dsfirstproj;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Driver extends Application {
    Scene Table ;
    public static ObservableList   list ;

    @Override
    public void start(Stage stage) throws IOException {
        BorderPane root = new BorderPane();


        BorderPane InsertScene = new BorderPane();
        Scene Insert = new Scene(InsertScene);
        InsertMovie insertMovie = new InsertMovie();

        BorderPane DeleteScene = new BorderPane();
        Scene Delete = new Scene(DeleteScene);


        Button chooseFileButtom = new Button("Choose File");
        Label chooseFileLabel = new Label("Choose File");
        chooseFileButtom.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open Resource File");
            fileChooser.setInitialDirectory(new File("C:\\Users\\HP\\Desktop\\fileForTheFirstProjectDS"));
            fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
            File file=fileChooser.showOpenDialog(stage);
            if (file != null) {
                // System.out.println(file.getPath());
                //f1=file;
                try {
                    Scanner scanner=new Scanner(file);
                    while (scanner.hasNextLine()) {
                        String [] M = scanner.nextLine().split(",");
                        Movie movie = new Movie(M[0],M[1],M[2],M[3],M[4],M[5]);
                        Movie.myList.add(movie);
                    }

                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                }

            }
            else
                System.out.println("No File Selected");


            BorderPane TableOfMovieScene = new BorderPane();

            TableOfMovie tableOfMovie = new TableOfMovie();
            TableOfMovieScene.setCenter(tableOfMovie.getvBox());

               list = Movie.myList.toObservableList();
            tableOfMovie.getTableOfMovie().setItems(list);

            // insert Movie -------------------------------------------------------------------------------------------------------------------------

            tableOfMovie.getInsertButton().setOnAction(actionEvent -> {

                InsertScene.setCenter( insertMovie.getvBox());

                stage.setScene(Insert);

            });

            insertMovie.getSaveButton().setOnAction(actionEvent -> {

                Movie newMovie = new Movie(insertMovie.getTitle().getText(),insertMovie.getDirector().getText(),insertMovie.getGenre().getText(),insertMovie.getYear().getText(),insertMovie.getRating().getText());
                Movie.myList.add(newMovie);
                list.add(newMovie);
                Movie.myList.add(newMovie);
                stage.setScene(Table);
            });
            insertMovie.getCancelButton().setOnAction(actionEvent -> {
                stage.setScene(Table);
            });

            //Delete MOvie ----------------------------------------------------------------------------------------------

            DeleteMovie deleteMovie = new DeleteMovie();
            tableOfMovie.getDeleteButton().setOnAction(actionEvent -> {
                DeleteScene.setCenter(deleteMovie.getVbox());
                stage.setScene(Delete);
            });
            deleteMovie.getDeleteButton().setOnAction(h -> {
                   if (Driver.list instanceof Movie){
                       System.out.println("dddd");
                Movie.myList.get(Integer.valueOf(deleteMovie.getTf().getText())).toString();
                System.out.println("jjj");
                        Movie theMovie = Movie.myList.get(Integer.valueOf(deleteMovie.getTf().getText()));
                        theMovie.toString();
                    System.out.println("ddddjjjjjj");
                        if(deleteMovie.getTf().getText().equals(theMovie.getID())) {
                            //Movie.myList.remove(theMovie);
                            Driver.list.remove(theMovie);
                            stage.setScene(Table);
                        }

                    }

            });




            Table = new Scene(TableOfMovieScene);

            stage.setScene(Table);


        });


        //insert Scene

        //BorderPane InsertScene = new BorderPane();

        //InsertMovie insertMovie = new InsertMovie();
        InsertScene.setCenter( insertMovie.getvBox());


        insertMovie.getSaveButton().setOnAction(e -> {

            Movie movie = new Movie(String.valueOf(Movie.myList.size()+1) , insertMovie.getTitle().getText(),insertMovie.getDirector().getText(),insertMovie.getGenre().getText(),insertMovie.getYear().getText(),insertMovie.getRating().getText());
            Movie.myList.add(movie);


        });

        insertMovie.getCancelButton().setOnAction(e -> {
            stage.setScene(Table);
        });


        //Scene Insert = new Scene(InsertScene);


        root.setCenter(chooseFileButtom);
        BorderPane.setAlignment(chooseFileButtom, Pos.CENTER);


        Scene scene = new Scene(root, 320, 240);


        stage.setTitle("the project !");
        stage.setScene(scene);
        stage.show();
    }


  /*  public Scene TableOfMovieScene() {

        BorderPane TableOfMovieScene = new BorderPane();


        TableOfMovie tableOfMovie = new TableOfMovie();
        TableOfMovieScene.setCenter(tableOfMovie.getvBox());

        ObservableList list = Movie.myList.toObservableList();
        tableOfMovie.getTableOfMovie().setItems(list);


        Scene Table = new Scene(TableOfMovieScene);
        return Table;
    }*/









    public static void main(String[] args) {
        launch();
    }
}
