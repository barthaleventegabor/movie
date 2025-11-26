// Név: Bartha Levente Gábor
// Osztály: II-N 
// 2025.11.26
package com.example.models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MovieSource implements DataAccessible<Movie> {
    Database database;
    public MovieSource(Database database) {
        this.database = database;
    }

    @Override
    public List<Movie> index() {
        try {
            return tryIndex();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    public List<Movie> tryIndex() throws SQLException {
        Connection conn = database.connect();
        String sql = "select * from movies";
        Statement  stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        List<Movie> movies = new ArrayList<>();
        while (rs.next()) {
            Movie movie = new Movie();
            movie.setId(rs.getInt("id"));
            movie.setTitle(rs.getString("title"));
            movie.setDirector(rs.getString("director"));
            movie.setRelease_year(rs.getInt("release_year"));
            movie.setGenre(rs.getString("genre"));

            movies.add(movie);
        }       
        return movies;

    }

    @Override
    public void store(Movie data) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'store'");
    }

    @Override
    public void update(Movie data, int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void destroy(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'destroy'");
    }

    
}
