import entity9.Processador;
import entity9.Memoria;
import entity9.Computador;

public class App9 {
    
    public static void main(String[] args) throws Exception {

        Processador processador = new Processador("XAZT-1000");
        Memoria memoria = new Memoria("16gB");

        Computador computador = new Computador(processador, memoria);
        
        System.out.println(computador.toString());
        
    }
}
