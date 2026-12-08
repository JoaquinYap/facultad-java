package main.java.abstractFactory;

public class EnvioNormal implements MetodoEnvio{
    @Override
    public void enviar() {
        System.out.println("ENVIO NORMAL");
    }
}
