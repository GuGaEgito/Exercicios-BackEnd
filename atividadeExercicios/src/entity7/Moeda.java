package entity7;

//enum com taxa de cambio relação real
public enum Moeda {
    REAL(1.0),
    DOLAR(5.50),
    EURO(6.00);

    private double taxaCambio;

    //con
    private Moeda(double taxaCambio) {
        this.taxaCambio = taxaCambio;
    }

    //get
    public double getTaxaCambio() {
        return taxaCambio;
    }

    //converte para real
    public double converterParaReal(double valor) {
        return valor * taxaCambio;
    }
}
