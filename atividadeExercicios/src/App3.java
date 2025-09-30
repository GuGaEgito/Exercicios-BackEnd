import entity3.Documento;
import entity3.Foto;
import entity3.Impressora;
import entity3.Imprimivel;

public class App3 {
    public static void main(String[] args) {
        //objetos e instancias
        Imprimivel doc = new Documento("Relatório Financeiro");
        Imprimivel foto = new Foto("foto_perfil.png");

        //impressora criada
        Impressora impressora = new Impressora();

        //---imprimindo----
        impressora.imprimirArquivo(doc);
        impressora.imprimirArquivo(foto);
    }
}


//injeção de dependência (a impressora aceita qualquer classe que implemente Imprimivel).