import entity5.DiaSemana;

public class App5 {
    public static void main(String[] args) {
        //try todos dias da semana
        for (DiaSemana dia : DiaSemana.values()) {
            System.out.println(dia.getMensagem());
        }
    }
}
