package main.java.prototype;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import main.java.builder.Usuario;
import main.java.factory.Libro;
@ToString
@NoArgsConstructor
@Data
public class Prestamo implements Cloneable{
        private Libro librousuario;
        private String fechaInicio, fechaFin;
        private Usuario usuario;
public Prestamo (Libro librousuario,String fechaInicio,String fechaFin, Usuario usuario){
    this.fechaFin=fechaFin;
            this.fechaInicio=fechaInicio;
            this.fechaFin=fechaFin;
            this.usuario=usuario;
            this.librousuario=librousuario;
}
@Override
    public Prestamo clone(){
    try {
        return (Prestamo) super.clone();
    } catch (CloneNotSupportedException e){
        throw new RuntimeException(e);
    }
}
public void mostrar(Prestamo p1){
    System.out.println(p1);
}
}
