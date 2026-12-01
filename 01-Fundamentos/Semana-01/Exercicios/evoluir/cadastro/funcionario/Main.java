package evoluir.cadastro.funcionario;
import evoluir.cadastro.funcionario.Funcionario;

import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Scanner entrada = new Scanner(System.in);

        System.out.print("Nome do funcionario: ");
        String nome = entrada.nextLine();
        System.out.print("Idade do funcionario: ");
        int idade = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Salário do funcionario: ");
        double salario = entrada.nextDouble();
        entrada.nextLine();
        System.out.print("Cargo do funcionario: ");
        String cargo = entrada.nextLine();

        Funcionario funcionario = new Funcionario(nome,idade,salario,cargo);

        System.out.print("\nTeste fazer um reajuste salarial.\nInforme o número da opção desejada:\n0 - Reajuste por percentual\n1 - Reajuste por valor\nOpção: ");
        int opcao = entrada.nextInt();
        entrada.nextLine();
        System.out.print("\nAgora informe o valor de acordo com a opção escolhida (Para percentual não use '%'\nValor/Percentual: ");
        double valor = entrada.nextDouble();
        entrada.nextLine();
        funcionario.reajusteSalarial(opcao, valor);

        System.out.print("\nTeste verificar se o funcionario recebe um salario mensal igual ou maior a um determinado valor.\nValor: ");
        valor = entrada.nextDouble();
        entrada.nextLine();
        funcionario.verificaRecebimento(valor);

        System.out.println("\nSerá impresso agora as informações do funcionario após as alterações e testes feitos.\n");
        funcionario.imprimirRelatorioFuncionario();

    }
}
