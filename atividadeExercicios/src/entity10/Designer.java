package entity10;

// Subclasse de MembroEquipe
public class Designer extends MembroEquipe {

    public Designer(String nome) {
        super(nome);
    }

    @Override
    public void trabalhar() {
        System.out.println(getNome() + " está criando o design da interface.");
    }
}
