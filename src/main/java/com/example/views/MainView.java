package com.example.views;

import java.util.List;

import com.example.models.Movie;

public class MainView {

    public void showMovies(List<Movie> movies){
        System.out.printf("%3s %20s %20s %4s %10s\n","Id","Cím","Rendező","Év","Műfaj");
        movies.forEach(
            (movie)->{System.out.printf("%3d %20s %20s %4d %10s\n",movie.getId(),movie.getTitle(),movie.getDirector(),movie.getRelease_year(),movie.getGenre());});
    }
    
}
