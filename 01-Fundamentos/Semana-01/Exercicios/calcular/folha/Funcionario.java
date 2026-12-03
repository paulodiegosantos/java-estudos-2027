package calcular.folha;

public class Funcionario {
    String nome;
    int idade;
    double salario;
    double salarioAnual;
    double salarioBase;
    String cargo;
    boolean situacao = true;

    public Funcionario(String nome, int idade, double salario, String cargo){
        this.nome = nome;
        this.idade = idade;
        this.salario = salario;
        this.salarioAnual = salario * 12;
        this.salarioBase = salario;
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

    public void calcularFolha(){
        double diferencaSalarial = this.salario - this.salarioBase;
        double percentualDiferenca = ((salario - salarioBase)/salarioBase)*100;
        double valorDescontos = this.salario * 8/100;
        double salarioLiquido = this.salario - valorDescontos;

        if(this.salario != this.salarioBase){
            System.out.println("===== Folha salarial (Calculo) =====" +
                    "\nValor bruto da diferença Salarial: " + diferencaSalarial +
                    "\nValor percentual da diferença Salarial: " + percentualDiferenca + "%" +
                    "\nSalário após o reajuste: " + this.salario +
                    "\nValor dos descontos (INSS: 8%): " + valorDescontos +
                    "\nSalário líquido: " + salarioLiquido
            );

            this.salarioBase = this.salario;
        }else{
            System.out.println("AVISO: O Salário não sofreu alterações, logo os valores referentes a esse caso foram omitidos!\n\n" +
                    "\n===== Folha salarial (Calculo) =====" +
                    "\nValor dos descontos (INSS: 8%): " + valorDescontos +
                    "\nSalário líquido: " + salarioLiquido
            );
        }
    }

    public boolean getSituacao(){
        return this.situacao;
    }

}
