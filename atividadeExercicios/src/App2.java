import entity2.Circulo;
import entity2.Retangulo;
import entity2.FormaGeometrica;

public class App2 {
    public static void main(String[] args) {
        //objet criados e instanciados 
        //usando polimorfismo para chamar o metodo calcularArea
        FormaGeometrica circulo = new Circulo(5.0);
        FormaGeometrica retangulo = new Retangulo(4.0, 6.0);


        //print areas
        System.out.println("Área do Círculo: " + circulo.calcularArea());
        //Area= π × raio>2 =3.14159 × 5>2  =3.14159×25 ≈ 78.53981633974483
        System.out.println("Área do Retângulo: " + retangulo.calcularArea());
        //Area= largura × altura = 4 × 6 = 24
    }
}
