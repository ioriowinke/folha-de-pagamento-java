public class FuncionarioProducao extends Funcionario {
    private int qtdePecas;
    private double valorPeca;

    public FuncionarioProducao(String nome, int matricula, double salarioBase, int qtdePecas, double valorPeca) {
        super(nome, matricula, salarioBase);
        this.qtdePecas = qtdePecas;
        this.valorPeca = valorPeca;
    }

    @Override
    public double calcularSalario() {
        double bonus = qtdePecas * valorPeca;
        return salarioBase + bonus;
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Funcionário de Produção ---");
        super.exibirDados();
        System.out.println("Peças produzidas: " + qtdePecas);
        System.out.println("Valor por peça: R$ " + valorPeca);
        System.out.println("Bônus: R$ " + (qtdePecas * valorPeca));
    }
}