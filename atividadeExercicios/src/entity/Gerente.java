package entity;

//herda
public class Gerente extends Funcionarios {

    //cons
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double calcularBonus() {
        return getSalario() * 0.20;
    }

    //bonus 20%
}
