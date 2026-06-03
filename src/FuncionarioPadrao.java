public class FuncionarioPadrao extends Funcionario {

    public FuncionarioPadrao(String nome, int matricula, double salarioBase) {
        super(nome, matricula, salarioBase);
    }

    @Override
    public double calcularSalario() {
        return salarioBase;
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Funcionário Padrão ---");
        super.exibirDados();
    }
}