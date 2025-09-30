package entity3;

//class doc implementando interface
public class Documento implements Imprimivel {
    private String titulo;

    //cons
    public Documento(String titulo) {
        this.titulo = titulo;
    }

    //get set
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo documento: " + titulo);
    }
}
