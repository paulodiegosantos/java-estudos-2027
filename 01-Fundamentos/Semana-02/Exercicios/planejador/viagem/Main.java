package planejador.viagem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);

        System.out.print("===== Planejador de viagens =====" +
                "\nPara podermos iniciar o programa e planejar a viagem precisamos que alguns dados sejam passados antes. Informe os dados pedidos a seguir." +
                "\n\nquantidade de dias da viagem: "
        );
        int qtdDiasViagem = entrada.nextInt();

        System.out.print("quantidade de viajantes: ");
        int qtdViajantes = entrada.nextInt();

        System.out.print("custo diário da hospedagem: ");
        double custoDiaHospedagem = entrada.nextDouble();

        System.out.print("custo diário da alimentação por pessoa: ");
        double custoDiaAlimentacaoPessoa = entrada.nextDouble();

        System.out.print("custo total do transporte: ");
        double custoTotalTransporte = entrada.nextDouble();

        System.out.print("orçamento disponível para a viagem: ");
        double orcamentoViagem = entrada.nextDouble();

        Planejador planejamento = new Planejador(qtdDiasViagem, qtdViajantes, custoDiaHospedagem, custoDiaAlimentacaoPessoa, custoTotalTransporte, orcamentoViagem);

        int opcao = 1;

        System.out.println("\n\nPrograma iniciado!\n");

        do{
            System.out.print("\n\n===== MENU =====" +
                    "\n1 - Calcular hospedagem" +
                    "\n2 - Calcular alimentação" +
                    "\n3 - Calcular Transporte" +
                    "\n4 - Calcular custo total" +
                    "\n5 - Calcular custo por pessoa" +
                    "\n6 - Verificar orçamento" +
                    "\n7 - Exibir relatório" +
                    "\n0 - Encerrar sistema" +
                    "\n\nOpção: "
            );
            opcao = entrada.nextInt();

            switch (opcao){
                case 1 -> System.out.print("O custo da hospedagem é R$ " + planejamento.calcularHospedagem());
                case 2 -> System.out.print("O custo da alimentação é R$ " + planejamento.calcularAlimentacao());
                case 3 -> System.out.print("O custo do transporte é R$ " + planejamento.getCustoTotalTransporte());
                case 4 -> System.out.print("O custo total da viagem é R$ " + planejamento.calcularCustoTotal());
                case 5 -> System.out.print("O custo da viagem por pessoa é R$ " + planejamento.calcularCustoPorPessoa());
                case 6 -> System.out.print("O orçamento para a viagem " + (planejamento.verificarOrcamento() ? "COBRE OS CUSTOS." : "NÂO COBRE OS CUSTOS."));
                case 7 -> planejamento.exibirRelatorio();
                case 0 -> System.out.println("Programa encerrado.");
                default -> System.out.println("Você selecionou uma opção inválida! Escolha o número de uma opção do menu.");
            }
        }
        while(opcao != 0);
    }
}
