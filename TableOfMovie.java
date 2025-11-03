package com.example.dsfirstproj;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class TableOfMovie {

    private TableView <Movie> tableOfMovie;

    private TableColumn<Movie, String> Title;
    private TableColumn<Movie, String> ID;
    private TableColumn<Movie, String> Director;
    private TableColumn<Movie, String> Genre;
    private TableColumn<Movie, String> Year;
    private TableColumn<Movie, String> Rating;

    private Button insertButton;
    private Button deleteButton;
    private Button searchButton;
    private Button DisplayStatistics ;

    private VBox vBox;

    static ObservableList<Movie> arr ;

    public Button getInsertButton() {
        return insertButton;
    }

    public void setInsertButton(Button insertButton) {
        this.insertButton = insertButton;
    }

    public Button getDeleteButton() {
        return deleteButton;
    }

    public void setDeleteButton(Button deleteButton) {
        this.deleteButton = deleteButton;
    }

    public Button getSearchButton() {
        return searchButton;
    }

    public void setSearchButton(Button searchButton) {
        this.searchButton = searchButton;
    }

    public Button getDisplayStatistics() {
        return DisplayStatistics;
    }

    public void setDisplayStatistics(Button displayStatistics) {
        DisplayStatistics = displayStatistics;
    }

    public TableOfMovie() {

        tableOfMovie = new TableView<>();

        Title = new TableColumn<>("Title");
        Title.setCellValueFactory(new PropertyValueFactory<>("Title"));
        ID = new TableColumn<>("ID");
        ID.setCellValueFactory(new PropertyValueFactory<>("ID"));
        Director = new TableColumn<>("Director");
        Director.setCellValueFactory(new PropertyValueFactory<>("Director"));
        Genre = new TableColumn<>("Genre");
        Genre.setCellValueFactory(new PropertyValueFactory<>("Genre"));
        Year = new TableColumn<>("Year");
        Year.setCellValueFactory(new PropertyValueFactory<>("Year"));
        Rating = new TableColumn<>("Rating");
        Rating.setCellValueFactory(new PropertyValueFactory<>("Rating"));

        tableOfMovie.getColumns().addAll(Title, ID, Director, Genre, Year, Rating);
        //tableOfMovie.setEditable(false);
        arr = Movie.myList.toObservableList();


        insertButton = new Button("Insert");
        deleteButton = new Button("Delete");
        searchButton = new Button("Search");
        DisplayStatistics = new Button("Display Statistics");




        vBox = new VBox();
        vBox.getChildren().addAll(tableOfMovie , insertButton ,deleteButton,searchButton,DisplayStatistics);

    }

    public TableView<Movie> getTableOfMovie() {
        return tableOfMovie;
    }

    public void setTableOfMovie(TableView<Movie> tableOfMovie) {
        this.tableOfMovie = tableOfMovie;
    }

    public TableColumn<Movie, String> getTitle() {
        return Title;
    }

    public void setTitle(TableColumn<Movie, String> title) {
        Title = title;
    }

    public TableColumn<Movie, String> getID() {
        return ID;
    }

    public void setID(TableColumn<Movie, String> ID) {
        this.ID = ID;
    }

    public TableColumn<Movie, String> getDirector() {
        return Director;
    }

    public void setDirector(TableColumn<Movie, String> director) {
        Director = director;
    }

    public TableColumn<Movie, String> getGenre() {
        return Genre;
    }

    public void setGenre(TableColumn<Movie, String> genre) {
        Genre = genre;
    }

    public TableColumn<Movie, String> getYear() {
        return Year;
    }

    public void setYear(TableColumn<Movie, String> year) {
        Year = year;
    }

    public TableColumn<Movie, String> getRating() {
        return Rating;
    }

    public void setRating(TableColumn<Movie, String> rating) {
        Rating = rating;
    }

    public VBox getvBox() {
        return vBox;
    }

    public void setvBox(VBox vBox) {
        this.vBox = vBox;
    }
}
