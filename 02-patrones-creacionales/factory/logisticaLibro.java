package main.java.factory;

import lombok.EqualsAndHashCode;

@EqualsAndHashCode
public class logisticaLibro {
public static Libro crearLibro(String tipo){
    if(tipo.equals("digital"))return new LibroDigital();
    else return new LibroFisico();

}
}
