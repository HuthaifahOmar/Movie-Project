package com.example.dsfirstproj;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class InsertMovie {

    private TextField Title;
    private TextField Director;
    private TextField Year;
    private TextField Genre;
    private TextField Rating;

    private Label TitleLabel;
    private Label DirectorLabel;
    private Label YearLabel;
    private Label GenreLabel;
    private Label RatingLabel;

    private HBox TitleBox;
    private HBox DirectorBox;
    private HBox YearBox;
    private HBox GenreBox;
    private HBox RatingBox;


    private MenuItem TVShow;
    private MenuItem Documentation;
    private MenuItem SciFi;
    private MenuItem Animation;
    private MenuItem ShortFilm;

    private MenuItem No1;
    private MenuItem No2;
    private MenuItem No3;
    private MenuItem No4;
    private MenuItem No5;

    private ContextMenu RatingMenu;
    private ContextMenu GenreMenu;

    private Button saveButton;
    private Button cancelButton;
    HBox ButtonBox;

    private VBox vBox ;
    public InsertMovie() {
        Title = new TextField();
        TitleLabel = new Label("Title");
        TitleBox = new HBox();
        TitleBox.getChildren().addAll(Title, TitleLabel);

        Director = new TextField();
        DirectorLabel = new Label("Director");
        DirectorBox = new HBox();
        DirectorBox.getChildren().addAll(Director, DirectorLabel);

        Year = new TextField();
        YearLabel = new Label("Year");
        YearBox = new HBox();
        YearBox.getChildren().addAll(Year, YearLabel);

        Genre = new TextField();
        GenreLabel = new Label("Genre");
        GenreBox = new HBox();
        GenreBox.getChildren().addAll(Genre, GenreLabel);

        Rating = new TextField();
        RatingLabel = new Label("Rating");
        RatingBox = new HBox();
        RatingBox.getChildren().addAll(Rating, RatingLabel);

        RatingMenu = new ContextMenu();
        GenreMenu = new ContextMenu();

        saveButton = new Button("Save");
        cancelButton = new Button("Cancel");
        ButtonBox = new HBox();
        ButtonBox.getChildren().addAll(saveButton, cancelButton);

        TVShow = new MenuItem("TVShow");
        Documentation = new MenuItem("Documentation");
        SciFi = new MenuItem("SciFi");
        Animation = new MenuItem("Animation");
        ShortFilm = new MenuItem("ShortFilm");

        TVShow.setOnAction(event -> {
            String text = TVShow.getText();
            Genre.setText(text);
        });
        Documentation.setOnAction(event -> {
            String text = Documentation.getText();
            Genre.setText(text);
        });
        SciFi.setOnAction(event -> {
            String text = SciFi.getText();
            Genre.setText(text);
        });
        Animation.setOnAction(event -> {
            String text = Animation.getText();
            Genre.setText(text);
        });
        ShortFilm.setOnAction(event -> {
            String text = ShortFilm.getText();
            Genre.setText(text);
        });
        Genre.setEditable(false);


        No1 = new MenuItem("1");
        No2 = new MenuItem("2");
        No3 = new MenuItem("3");
        No4 = new MenuItem("4");
        No5 = new MenuItem("5");

        No1.setOnAction(event -> {
            String text = No1.getText();
            Rating.setText(text);
        });
        No2.setOnAction(event -> {
            String text = No2.getText();
            Rating.setText(text);
        });
        No3.setOnAction(event -> {
            String text = No5.getText();
            Rating.setText(text);
        });
        No4.setOnAction(event -> {
            String text = No4.getText();
            Rating.setText(text);
        });
        No5.setOnAction(event -> {
            String text = No5.getText();
            Rating.setText(text);
        });
        Rating.setEditable(false);


        GenreMenu.getItems().addAll(TVShow , Documentation,SciFi,Animation,ShortFilm);
        Genre.setContextMenu(GenreMenu);
        RatingMenu.getItems().addAll(No1,No2,No3,No4,No5);
        Rating.setContextMenu(RatingMenu);


         vBox = new VBox();
        vBox.getChildren().addAll(TitleBox, DirectorBox, YearBox, GenreBox, RatingBox , ButtonBox);
    }

    public TextField getTitle() {
        return Title;
    }

    public void setTitle(TextField title) {
        Title = title;
    }

    public TextField getDirector() {
        return Director;
    }

    public void setDirector(TextField director) {
        Director = director;
    }

    public TextField getYear() {
        return Year;
    }

    public void setYear(TextField year) {
        Year = year;
    }

    public TextField getGenre() {
        return Genre;
    }

    public void setGenre(TextField genre) {
        Genre = genre;
    }

    public TextField getRating() {
        return Rating;
    }

    public void setRating(TextField rating) {
        Rating = rating;
    }

    public Label getTitleLabel() {
        return TitleLabel;
    }

    public void setTitleLabel(Label titleLabel) {
        TitleLabel = titleLabel;
    }

    public Label getDirectorLabel() {
        return DirectorLabel;
    }

    public void setDirectorLabel(Label directorLabel) {
        DirectorLabel = directorLabel;
    }

    public Label getYearLabel() {
        return YearLabel;
    }

    public void setYearLabel(Label yearLabel) {
        YearLabel = yearLabel;
    }

    public Label getGenreLabel() {
        return GenreLabel;
    }

    public void setGenreLabel(Label genreLabel) {
        GenreLabel = genreLabel;
    }

    public Label getRatingLabel() {
        return RatingLabel;
    }

    public void setRatingLabel(Label ratingLabel) {
        RatingLabel = ratingLabel;
    }

    public HBox getTitleBox() {
        return TitleBox;
    }

    public void setTitleBox(HBox titleBox) {
        TitleBox = titleBox;
    }

    public HBox getDirectorBox() {
        return DirectorBox;
    }

    public void setDirectorBox(HBox directorBox) {
        DirectorBox = directorBox;
    }

    public HBox getYearBox() {
        return YearBox;
    }

    public void setYearBox(HBox yearBox) {
        YearBox = yearBox;
    }

    public HBox getGenreBox() {
        return GenreBox;
    }

    public void setGenreBox(HBox genreBox) {
        GenreBox = genreBox;
    }

    public HBox getRatingBox() {
        return RatingBox;
    }

    public void setRatingBox(HBox ratingBox) {
        RatingBox = ratingBox;
    }

    public MenuItem getTVShow() {
        return TVShow;
    }

    public void setTVShow(MenuItem TVShow) {
        this.TVShow = TVShow;
    }

    public MenuItem getDocumentation() {
        return Documentation;
    }

    public void setDocumentation(MenuItem documentation) {
        Documentation = documentation;
    }

    public MenuItem getSciFi() {
        return SciFi;
    }

    public void setSciFi(MenuItem sciFi) {
        SciFi = sciFi;
    }

    public MenuItem getAnimation() {
        return Animation;
    }

    public void setAnimation(MenuItem animation) {
        Animation = animation;
    }

    public MenuItem getShortFilm() {
        return ShortFilm;
    }

    public void setShortFilm(MenuItem shortFilm) {
        ShortFilm = shortFilm;
    }

    public MenuItem getNo1() {
        return No1;
    }

    public void setNo1(MenuItem no1) {
        No1 = no1;
    }

    public MenuItem getNo2() {
        return No2;
    }

    public void setNo2(MenuItem no2) {
        No2 = no2;
    }

    public MenuItem getNo3() {
        return No3;
    }

    public void setNo3(MenuItem no3) {
        No3 = no3;
    }

    public MenuItem getNo4() {
        return No4;
    }

    public void setNo4(MenuItem no4) {
        No4 = no4;
    }

    public MenuItem getNo5() {
        return No5;
    }

    public void setNo5(MenuItem no5) {
        No5 = no5;
    }

    public ContextMenu getRatingMenu() {
        return RatingMenu;
    }

    public void setRatingMenu(ContextMenu ratingMenu) {
        RatingMenu = ratingMenu;
    }

    public ContextMenu getGenreMenu() {
        return GenreMenu;
    }

    public void setGenreMenu(ContextMenu genreMenu) {
        GenreMenu = genreMenu;
    }

    public Button getSaveButton() {
        return saveButton;
    }

    public void setSaveButton(Button saveButton) {
        this.saveButton = saveButton;
    }

    public Button getCancelButton() {
        return cancelButton;
    }

    public void setCancelButton(Button cancelButton) {
        this.cancelButton = cancelButton;
    }

    public VBox getvBox() {
        return vBox;
    }

    public void setvBox(VBox vBox) {
        this.vBox = vBox;
    }
}
