// Név: Bartha Levente Gábor
// Osztály: II-N 
// 2025.11.26

package com.example.controllers;

import java.util.List;

import com.example.models.Movie;
import com.example.models.MovieSource;
import com.example.models.Sqlite;
import com.example.views.MainView;

public class MainController {
    MovieSource movieSource = new MovieSource(new Sqlite());
    public void start(){
        List<Movie> movieList = movieSource.index();
        MainView mainView = new MainView();
        mainView.showMovies(movieList);
    }
}
