public class FuncionarioComissionado extends Funcionario {
    private double vendas;
    private double percentualComissao;

    public FuncionarioComissionado(String nome, int matricula, double salarioBase, double vendas, double percentualComissao) {
        super(nome, matricula, salarioBase);
        this.vendas = vendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        double comissao = vendas * percentualComissao / 100;
        return salarioBase + comissao;
    }

    @Override
    public void exibirDados() {
        System.out.println("--- Funcionário Comissionado ---");
        super.exibirDados();
        System.out.println("Vendas: R$ " + vendas);
        System.out.println("Comissão: R$ " + (vendas * percentualComissao / 100));
    }
}