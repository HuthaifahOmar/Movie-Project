package com.example.dsfirstproj;

import java.util.ArrayList;

public class Movie {

    private  String ID ;
    private String Title;
    private String Director;
    private String Genre;
    private String Year;
    private String Rating;
    private static int i =0;


    //public static ArrayList<Movie> movieList = new ArrayList<Movie>();
    public static MyList <Movie> myList = new MyList();
    public Movie(String ID, String title, String director, String genre, String year, String rating) {
       int g = Integer.valueOf(ID);
       ID = String.valueOf(g);
        this.ID = ID;
        Title = title;
        Director = director;
        Genre = genre;
        Year = year;
        Rating = rating;
        i = Integer.valueOf(ID);
    }

    public Movie(String title, String director, String genre, String year, String rating) {
        this.ID = String.valueOf(i+1);
        Title = title;
        Director = director;
        Genre = genre;
        Year = year;
        Rating = rating;
        i++;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "ID='" + ID + '\'' +
                ", Title='" + Title + '\'' +
                ", Director='" + Director + '\'' +
                ", Genre='" + Genre + '\'' +
                ", Year='" + Year + '\'' +
                ", Rating='" + Rating + '\'' +
                '}';
    }

    public String getRating() {
        return Rating;
    }

    public void setRating(String rating) {
        Rating = rating;
    }

    public String getYear() {
        return Year;
    }

    public void setYear(String year) {
        Year = year;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String genre) {
        Genre = genre;
    }

    public String getDirector() {
        return Director;
    }

    public void setDirector(String director) {
        Director = director;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }


}
