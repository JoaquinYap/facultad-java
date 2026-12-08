package main.java.abstractFactory;

public class EnvioExpress implements MetodoEnvio {
    @Override
    public void enviar() {
        System.out.println("ENVIO EXPRESS");
    }
}
