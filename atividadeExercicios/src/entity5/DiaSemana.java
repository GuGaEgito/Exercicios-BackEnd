package entity5;

//enum dia semana com método
public enum DiaSemana {
    SEGUNDA,
    TERCA,
    QUARTA,
    QUINTA,
    SEXTA,
    SABADO,
    DOMINGO;

    // Método que retorna uma mensagem diferente dependendo do dia
    public String getMensagem() {
        switch (this) {
            case SEGUNDA:
                return "Segunda-feira: Começo da semana!";
            case TERCA:
                return "Terça-feira: Continuando o trabalho.";
            case QUARTA:
                return "Quarta-feira: Metade da semana!";
            case QUINTA:
                return "Quinta-feira: Quase no fim!";
            case SEXTA:
                return "Sexta-feira: Último dia útil!";
            case SABADO:
                return "Sábado: Fim de semana!";
            case DOMINGO:
                return "Domingo: Dia de descanso.";
            default:
                return "Dia inválido.";
        }
    }
}
