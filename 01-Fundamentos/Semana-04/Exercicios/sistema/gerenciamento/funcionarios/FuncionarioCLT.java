package sistema.gerenciamento.funcionarios;

/*
Crie uma classe que herde de Funcionario.
- Atributo: salarioBase (double).
- Construtor recebendo nome, matrícula e salário.
- Sobrescreva calcularRemuneracao() para retornar o salário-base.
 */

public class FuncionarioCLT extends Funcionario {
    private double salarioBase;

    public FuncionarioCLT(String nome, String matricula, double salarioBase){
        super(nome, matricula);
        this.salarioBase = salarioBase;
    }

    @Override
    public double calcularRemuneracao(){
        return salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }
}
