package main.java.abstractFactory;

public class AdminFactory implements AbstractFactory {
    public InterfazUI crear() {return  new AdminUI();}
    public MetodoEnvio envios(){return new EnvioExpress();}
}
