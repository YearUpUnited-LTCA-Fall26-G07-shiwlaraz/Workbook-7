package com.pluralsight.UserInterface;

import com.pluralsight.data.FilmDAO;
import com.pluralsight.models.Film;

import java.util.List;

public class UserInterface {
    public void start() {
        FilmDAO filmDAO = new FilmDAO();

        try{
            List<Film> myFilms = filmDAO.getFilms();
            myFilms.forEach(System.out::println);
        }catch (Exception e) {
            System.out.print("There was an error" + e.getMessage())   ;
        }

    }
}
