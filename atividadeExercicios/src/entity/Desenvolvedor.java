package entity;

//herda
public class Desenvolvedor extends Funcionarios {

    public Desenvolvedor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public double calcularBonus() {
        return getSalario() * 0.10;
    }

    //10% bonus
}
