import entity7.Moeda;

public class App7 {
    public static void main(String[] args) {
        
        //inicializa e converte
        double valorDolar = 100;  
        double valorEuro = 50;    
        double valorReal = 200;   

        System.out.println(valorDolar + " Dólares = R$ " + Moeda.DOLAR.converterParaReal(valorDolar));
        System.out.println(valorEuro + " Euros = R$ " + Moeda.EURO.converterParaReal(valorEuro));
        System.out.println(valorReal + " Reais = R$ " + Moeda.REAL.converterParaReal(valorReal));
    }
}
