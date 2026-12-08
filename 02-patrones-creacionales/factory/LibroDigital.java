package main.java.factory;

import lombok.Data;
@Data

 class LibroDigital extends Libro {

     @Override
     public void mostrarLibro() {
         System.out.println("Es un libro digital");
     }

}