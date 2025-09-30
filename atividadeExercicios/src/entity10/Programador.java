package entity10;

// Subclasse de MembroEquipe
public class Programador extends MembroEquipe {

    public Programador(String nome) {
        super(nome);
    }

    @Override
    public void trabalhar() {
        System.out.println(getNome() + " está programando funcionalidades do sistema.");
    }
}
