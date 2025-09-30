import entity10.*;

public class App10 {
    public static void main(String[] args) {
        // Criando projeto
        Projeto projeto = new Projeto("Sistema de Gerenciamento");

        // Adicionando membros
        projeto.adicionarMembro(new Programador("Carlos"));
        projeto.adicionarMembro(new Programador("Ana"));
        projeto.adicionarMembro(new Designer("Mariana"));

        // Adicionando tarefas
        projeto.adicionarTarefa(new Tarefa("Implementar login", Prioridade.ALTA));
        projeto.adicionarTarefa(new Tarefa("Criar layout da tela inicial", Prioridade.MEDIA));
        projeto.adicionarTarefa(new Tarefa("Configurar banco de dados", Prioridade.URGENTE));

        // Exibindo informações do projeto
        projeto.exibirProjeto();
    }
}
