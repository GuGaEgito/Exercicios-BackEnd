package entity4;

//processa pagamentos
public class SistemaPagamento {

    public void processarPagamento(Pagavel pagamento) {
        pagamento.pagar();
    }
}
