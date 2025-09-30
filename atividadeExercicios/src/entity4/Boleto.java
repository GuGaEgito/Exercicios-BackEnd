package entity4;

//class que implementa o pagavel
public class Boleto implements Pagavel {
    private String codigoBarras;
    private double valor;

    public Boleto(String codigoBarras, double valor) {
        this.codigoBarras = codigoBarras;
        this.valor = valor;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }


    
    @Override
    public void pagar() {
        System.out.println("Pagando boleto no valor de R$ " + valor + 
                           " com código de barras: " + codigoBarras);
    }
}
