package entity10;

// Classe Tarefa
public class Tarefa {
    private String descricao;
    private Prioridade prioridade;

    public Tarefa(String descricao, Prioridade prioridade) {
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void exibirTarefa() {
        System.out.println("Tarefa: " + descricao + " | Prioridade: " + prioridade);
    }
}
