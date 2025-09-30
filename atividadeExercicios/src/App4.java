import entity4.*;

public class App4 {
    public static void main(String[] args) {

        //instanciando objetos pagaveis

        Pagavel boleto = new Boleto("34191.79001 01043.510047 91020.150008 4 56710000002000", 250.00);
        Pagavel cartao = new CartaoCredito("1234-5678-9012-3456", 500.00);

        //sisteminha de pagamento
        SistemaPagamento sistema = new SistemaPagamento();

        //processar pagamentos
        sistema.processarPagamento(cartao);
        sistema.processarPagamento(boleto);
    }
}
