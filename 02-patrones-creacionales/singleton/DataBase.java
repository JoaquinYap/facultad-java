package main.java.singleton;

import lombok.Data;
import lombok.EqualsAndHashCode;
import main.java.factory.Libro;

import java.util.ArrayList;
import java.util.List;
@EqualsAndHashCode


public class DataBase {
//Objetivo: Garantizar que la base de datos de libros tenga una sola instancia en toda la aplica
    private static DataBase instance;
    private List<Libro> libros;
    private DataBase(){
        //buscar los libros o algo asi
         //
        libros= new ArrayList<Libro>();
    }

    public static DataBase getInstance() {
        if (instance==null){
            instance= new DataBase();
        }
        System.out.println(instance);
        return instance;

    }

public void agregarLibro(Libro libro){
        libros.add(libro);
}
public List<Libro> getLibros(){
        return libros;
}
}
