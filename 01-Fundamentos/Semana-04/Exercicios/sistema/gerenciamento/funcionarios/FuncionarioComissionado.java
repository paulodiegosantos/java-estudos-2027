package sistema.gerenciamento.funcionarios;

public class FuncionarioComissionado extends Funcionario {
    private double salarioFixo;
    private int totalVendas;
    private double percentualComissao;

    public FuncionarioComissionado(String nome, String matricula, double salarioFixo, int totalvendas, double percentualComissao){
        super(nome, matricula);
        this.salarioFixo = salarioFixo;
        this.totalVendas = totalvendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularRemuneracao(){
        return salarioFixo + (totalVendas * percentualComissao / 100);
    }

    public double getSalarioFixo() {
        return salarioFixo;
    }

    public void setSalarioFixo(double salarioFixo) {
        this.salarioFixo = salarioFixo;
    }

    public int getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(int totalVendas) {
        this.totalVendas = totalVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
}
