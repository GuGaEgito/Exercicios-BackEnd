package entity8;

public class Carro {
    private String modelo;
    private int potencia;

    public Carro(String modelo, int potencia) {
        this.modelo = modelo;
        this.potencia = potencia;
    }

    public String getModelo() {
        return modelo;
    }

    public int getPotencia() {
        return potencia;
    }

    public void exibirInfo() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Potência: " + potencia + " CV");
    }
}
