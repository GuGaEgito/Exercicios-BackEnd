package entity2;

//herda
public class Circulo extends FormaGeometrica {
    private double raio;

    //constru
    public Circulo(double raio) {
        this.raio = raio;
    }

    //get e set
    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    
    @Override
    //metodo calcular area
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }
    
}
