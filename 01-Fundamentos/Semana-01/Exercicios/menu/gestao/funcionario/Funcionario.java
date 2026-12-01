package menu.gestao.funcionario;

public class Funcionario {
    String nome;
    int idade;
    double salario;
    double salarioAnual;
    String cargo;
    boolean situacao = true;

    public Funcionario(String nome, int idade, double salario, String cargo){
        this.nome = nome;
        this.idade = idade;
        this.salario = salario;
        this.salarioAnual = salario * 12;
        this.cargo = cargo;
    }

    public void imprimirDados(){
        System.out.println("\nNome: " + this.nome + "\nIdade: " + this.idade + "\nSalário: " + this.salario + "\nCargo: " + this.cargo + "\nSituação: " + ((this.situacao) ? "ativo" : "inativo"));
    }

    public void desativarFuncionario(){
        this.situacao = false;
    }

    public void ativarFuncionario(){
        this.situacao = true;
    }

    // Novas funcionalidades da classe Funcionario
    public void exibeSalarioAnual(){
        System.out.println("Salario anual: " + this.salarioAnual);
    }

    public void reajusteSalarial(int opcao, double valor){
        double valorReajuste = 0;
        if(opcao == 0){
            valorReajuste = this.salario*(valor/100);
        }else if(opcao == 1){
            valorReajuste = valor;
        }else{
            System.out.println("Foi selecionado uma forma de aumento de salario inválida ou inexistente. Por favor selecione uma opção válida.");
            return;
        }

        this.salario += valorReajuste;
        this.salarioAnual = this.salario * 12;

        System.out.println("O valor do reajuste foi de R$ " + valorReajuste + ".\nSalario atual: " + this.salario);
    }

    public void verificaRecebimento(double valor){
        if(this.salario >= valor){
            System.out.println("O funcionario " + this.nome + " recebe o valor " + this.salario + " sendo esse " + ((this.salario > valor) ? "maior" : "igual") + " ao valor comparativo de " + valor);
        }else{
            System.out.println("O funcionario não entrou na faixa de valor igual ou maior ao do comparativo");
        }
    }

    public void imprimirRelatorioFuncionario(){
        System.out.print(
                "Nome:" + this.nome +
                "\nIdade: " + this.idade +
                "\nCargo: " + this.cargo +
                "\nSalario: " + this.salario +
                "\nSalario anual: " + this.salarioAnual
        );
    }

    public boolean getSituacao(){
        return this.situacao;
    }

}
