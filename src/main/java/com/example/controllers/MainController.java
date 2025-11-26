package com.example.controllers;

import java.util.List;

import com.example.models.Movie;
import com.example.models.MovieSource;
import com.example.models.Sqlite;
import com.example.views.MainView;

public class MainController {
    MovieSource movieSource=new MovieSource(new Sqlite());
    
    public void start(){
        List<Movie> movies=movieSource.index();
        MainView mainView= new MainView();
        mainView.showMovies(movies);
    }
}
