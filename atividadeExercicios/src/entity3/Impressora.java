package entity3;

//class impressora e objeto imprimivel
public class Impressora {

    //metodo para imprimir qualquer objeto que implemente Imprimivel
    public void imprimirArquivo(Imprimivel arquivo) {
        arquivo.imprimir();
    }
}
