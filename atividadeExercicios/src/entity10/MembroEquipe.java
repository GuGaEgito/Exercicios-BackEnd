package entity10;

// Classe abstrata
public abstract class MembroEquipe {
    private String nome;

    public MembroEquipe(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    // Método abstrato que será implementado nas subclasses
    public abstract void trabalhar();
}
