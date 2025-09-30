import entity.Desenvolvedor;
import entity.Gerente;
import entity.Funcionarios;

public class App {
    public static void main(String[] args) {
        //instanciando
        Funcionarios gerente = new Gerente("Carlos", 8000.0);
        Funcionarios dev = new Desenvolvedor("Ana", 5000.0);

        //bonus gerente
        gerente.exibirInfo();
        System.out.println("Bônus: R$ " + gerente.calcularBonus());
        System.out.println("---------------------------");

        //bonus dev
        dev.exibirInfo();
        System.out.println("Bônus: R$ " + dev.calcularBonus());
    }
}
