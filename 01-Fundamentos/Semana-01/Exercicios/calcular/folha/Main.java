package calcular.folha;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Funcionario funcionario = new Funcionario("João (teste)",20,2000,"programador");
        int opcao = 0;
        double valor = 0;

        do{
            System.out.print("\n\n======== MENU ========" +
                    "\n1 - Verificar se funcionario recebe acima de um valor." +
                    "\n2 - Reajustar salario" +
                    "\n3 - Consultar situação" +
                    "\n4 - Exibir relatório" +
                    "\n5 - Calcular folha" +
                    "\n6 - Encerrar programa" +
                    "\nDigite o número da opção: ");
            opcao = entrada.nextInt();

            switch(opcao){
                case 1:
                    System.out.print("\nInforme qual valor você quer comparar com o salario atual do funcionario.\nValor: ");
                    valor = entrada.nextDouble();
                    funcionario.verificaRecebimento(valor);
                    break;
                case 2:
                    System.out.print("\nInforme o número da opção desejada:\n0 - Reajuste por percentual\n1 - Reajuste por valor\nOpção: ");
                    opcao = entrada.nextInt();
                    entrada.nextLine();
                    System.out.print("\nAgora informe o valor de acordo com a opção escolhida (Para percentual não use '%'\nValor/Percentual: ");
                    valor = entrada.nextDouble();
                    funcionario.reajusteSalarial(opcao,valor);
                    break;
                case 3:
                    String status =  (funcionario.getSituacao()) ? "Ativo" : "Inativo";
                    System.out.println("\n\nO funcionario esta: [" + status + "]");
                    break;
                case 4:
                    System.out.println("\n\nRelatório impresso:");
                    funcionario.imprimirRelatorioFuncionario();
                    break;
                case 5:
                    System.out.println("\n\n");
                    funcionario.calcularFolha();
                    break;
                case 6:
                    System.out.print("\n\nPrograma encerrado.");
                    break;
                default:
                    System.out.println("\n\nVocê tentou selecionar uma opção fora das listadas no menu.\nSELECIONE UMA OPÇÂO VÁLIDA!.");
            }
        }while(opcao != 6);
    }
}
