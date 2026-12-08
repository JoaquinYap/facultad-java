package main.java.abstractFactory;

public class UsuarioFactory implements AbstractFactory{
    public InterfazUI crear(){return new UsuarioUI();}
    public MetodoEnvio envios(){return new EnvioNormal();}

}
