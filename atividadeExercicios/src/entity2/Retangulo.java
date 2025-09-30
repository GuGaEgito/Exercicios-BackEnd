package entity2;

//herda
public class Retangulo extends FormaGeometrica {
    //atributos necessarios
    private double largura;
    private double altura;

    //constru
    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    //get set
    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    //met calcular area
    public double calcularArea() {
        return largura * altura;
    }
}
