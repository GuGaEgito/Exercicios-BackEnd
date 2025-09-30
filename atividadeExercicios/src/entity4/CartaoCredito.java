package entity4;

// implementa pagavel tbm
public class CartaoCredito implements Pagavel {
    private String numeroCartao;
    private double valor;

    public CartaoCredito(String numeroCartao, double valor) {
        this.numeroCartao = numeroCartao;
        this.valor = valor;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public void pagar() {
        System.out.println("Pagando R$ " + valor + 
                           " com cartão de crédito nº: " + numeroCartao);
    }
}
