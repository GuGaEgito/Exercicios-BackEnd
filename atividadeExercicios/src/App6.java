import entity6.NivelPrioridade;

public class App6 {
    public static void main(String[] args) {
        //tentando todos niveis de prioridade
        NivelPrioridade p1 = NivelPrioridade.BAIXA;
        NivelPrioridade p2 = NivelPrioridade.MEDIA;
        NivelPrioridade p3 = NivelPrioridade.ALTA;
        NivelPrioridade p4 = NivelPrioridade.URGENTE;

        System.out.println(p1 + " -> nível " + p1.getNivel());
        System.out.println(p2 + " -> nível " + p2.getNivel());
        System.out.println(p3 + " -> nível " + p3.getNivel());
        System.out.println(p4 + " -> nível " + p4.getNivel());
    }
}
