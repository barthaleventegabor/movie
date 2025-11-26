// Név: Bartha Levente Gábor
// Osztály: II-N 
// 2025.11.26
package com.example.views;

import java.util.List;

import com.example.models.Movie;



public class MainView {
    public void showMovies(List<Movie> movieList){
        System.out.printf(
            "%3s  %-20s  %-20s  %4s\n",
            "Id", "Cím", "Rendező", "Év"
        );
        movieList.forEach((movie)->{
            System.out.printf(
                "%3d  %-20s  %-20s  %4d\n",
                movie.getId(),
                movie.getTitle(),
                movie.getDirector(),
                movie.getRelease_year()
                //A minta alapján a "genre" mezőt nem kell kiírni
            );
        });
    }
}
