package com.example.models;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MovieSource implements DataAccessible<Movie> {

    Database database;

    public MovieSource(Database database){
        this.database=database;
    }

    @Override
    public List<Movie> index() {
        try {
            return tryIndex();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            e.printStackTrace();
            return null;
        }   
    }

    @Override
    public void store(Movie data) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void update(Movie data, int id) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void destroy(int id) {
        // TODO Auto-generated method stub
        
    }
    
    private List<Movie> tryIndex() throws SQLException{
        Connection connection=database.connect();
        String query="SELECT * FROM movies";
        Statement statement=connection.createStatement();

        ResultSet results=statement.executeQuery(query);

        List<Movie> movies=new ArrayList<>();

        while (results.next()) {
            Movie mov=new Movie();
            mov.setId(results.getInt("id"));
            mov.setTitle(results.getString("title"));
            mov.setDirector(results.getString("director"));
            mov.setRelease_year(results.getInt("release_year"));
            mov.setGenre(results.getString("genre"));

            movies.add(mov);
        }
        return movies;
    }
}
