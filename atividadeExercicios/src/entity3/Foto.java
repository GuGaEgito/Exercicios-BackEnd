
package entity3;

//class foto implementa imprimivel
public class Foto implements Imprimivel {
    private String nomeArquivo;

    //cons
    public Foto(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    //get set
    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo foto: " + nomeArquivo);
    }
}
