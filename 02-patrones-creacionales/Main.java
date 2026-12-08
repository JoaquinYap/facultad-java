package main.java;
import main.java.abstractFactory.*;
import main.java.builder.Usuario;
import main.java.factory.Libro;

import main.java.singleton.DataBase;
import main.java.factory.logisticaLibro;
import main.java.prototype.Prestamo;

import static main.java.singleton.DataBase.getInstance;


public class Main {

    public static void main(String[] args) {
        System.out.println("uso de SINGLETON");
       DataBase n1= getInstance();
       DataBase n2= getInstance();
        System.out.println("uso de FACTORY");
       Libro l1 = logisticaLibro.crearLibro("digital");
       Libro l2 = logisticaLibro.crearLibro("fisico");
                l1.mostrarLibro();
                l2.mostrarLibro();
n2.agregarLibro(l1);
n1.agregarLibro(l2);
        System.out.println(n1.getLibros());
        System.out.println("uso de ABSTRACT FACTORY");
        AbstractFactory factory= new AdminFactory();
        InterfazUI interfazUI= factory.crear();
        MetodoEnvio metodoEnvio=factory.envios();
        interfazUI.soy();
        metodoEnvio.enviar();
        AbstractFactory factory1=new UsuarioFactory();
        InterfazUI interfazUI1=factory1.crear();
        MetodoEnvio metodoEnvio1=factory1.envios();
        interfazUI1.soy();
        metodoEnvio1.enviar();
        System.out.println("uso de BUILDER");
        Usuario usuario1=new Usuario.Builder()
                .setDireccion("la colonia")
                .setEmail("rocar@gmail.com")
                .build();
usuario1.mostrar(usuario1);
Usuario usuario2=new Usuario.Builder()
        .setNombre("Facu")
        .setTelefono("2615336765")
        .build();
usuario2.mostrar(usuario2);
        System.out.println("uso de PROTOTYPE");
        Prestamo base= new Prestamo();
        base.setFechaInicio("12/12/12");
        base.setUsuario(usuario2);
        Prestamo copia= base.clone();
        Prestamo copia2=base.clone();
        System.out.println("base prestamo: ");
        base.mostrar(base);
        System.out.println("copia 1");
        copia.mostrar(copia);
        copia.setUsuario(usuario1);
        System.out.println("copia1 despues de modificar el usuario: ");
        copia.mostrar(copia);
        System.out.println("base despues de modificar la copia");
        base.mostrar(base);
        System.out.println("copia2");
        copia2.mostrar(copia2);
    }




}
