public abstract class Funcionario {
    protected String nome;
    protected int matricula;
    protected double salarioBase;

    public Funcionario(String nome, int matricula, double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Fixo: " + salarioBase);
        System.out.println("Salário Final: " + calcularSalario());
    }
}