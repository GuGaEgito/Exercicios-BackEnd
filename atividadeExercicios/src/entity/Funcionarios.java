package entity;

//classe abstrata
public abstract class Funcionarios {
    private String nome;
    private double salario;

    //construtor
    public Funcionarios(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    //get set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    //metodo abs
    public abstract double calcularBonus();

    //metodo comum
    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + salario);
    }
}
