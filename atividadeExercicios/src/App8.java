import entity8.Carro;

public class App8 {
    public static void main(String[] args) {
        //carros com potencia de motores diferentes
        Carro carro1 = new Carro("Fusca", 60);
        Carro carro2 = new Carro("Ferrari", 800);

        //print info
        carro1.exibirInfo();
        System.out.println("-------------------------");
        carro2.exibirInfo();
    }
}
