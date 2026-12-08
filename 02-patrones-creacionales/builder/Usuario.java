package main.java.builder;

import lombok.ToString;

import java.util.Date;
@ToString
public class Usuario {
private String nombre;
private String email, direccion;
private String telefono;
private Date fechaNacimiento;
public Usuario(Builder builder){
    this.telefono= builder.telefono;
    this.email=builder.email;
    this.fechaNacimiento=builder.fechaNacimiento;
    this.nombre=builder.nombre;
    this.direccion=builder.direccion;
}
public void mostrar(Usuario usuario1){
    System.out.println(usuario1);
}
public static class Builder{
        private String nombre;
        private String email, direccion;
        private String telefono;
        private Date fechaNacimiento;
    public Builder setNombre(String nombre){ this.nombre=nombre;return this;}
    public Builder setEmail(String email){this.email=email; return this;}
    public Builder setDireccion(String direccion){this.direccion=direccion;return this;}
    public Builder setTelefono(String telefono){this.telefono=telefono; return this;}
    public Builder setFechaNacimiento(Date fechaNacimiento){this.fechaNacimiento=fechaNacimiento; return this;}

    public Usuario build(){

       return new Usuario(this);
    }
}

}
