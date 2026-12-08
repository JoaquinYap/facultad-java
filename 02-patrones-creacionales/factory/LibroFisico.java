package main.java.factory;

import lombok.Data;

@Data
class LibroFisico extends Libro {
    @Override
    public void mostrarLibro() {
        System.out.println("Es un LIBRO FISICO");
    }
}
