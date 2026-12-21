package sistema.produtos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        Produto produto01 = new Produto();
        Produto produto02 = new Produto();

        System.out.println("Informe os dados de dois produtos.");

        for(int i = 0; i < 2; i++){
            System.out.println("Cadastro do produto 0" + (i+1));
            System.out.print("Nome do produto: ");
            String nome = entrada.nextLine();
            System.out.print("Preço do produto: ");
            double preco = entrada.nextDouble();
            System.out.print("Quantidade do produto: ");
            double quantidade = entrada.nextDouble();
            entrada.nextLine();

            if(i == 0){
                produto01.nome = nome;
                produto01.preco = preco;
                produto01.quantidade = quantidade;
            }else{
                produto02.nome = nome;
                produto02.preco = preco;
                produto02.quantidade = quantidade;
            }
        }

        System.out.println("====== exibição dos dados dos produtos ======");
        produto01.exibirInformacoes();
        produto02.exibirInformacoes();

        System.out.print("Vamos atualizar o preço do produto [" + produto01.nome + "].\nNovo preço: ");
        produto01.atualizarPreco(entrada.nextDouble());

        System.out.print("Vamos atualizar a quantidade do produto [" + produto02.nome + "].\nNova quantidade: ");
        produto02.atualizarQuantidade(entrada.nextDouble());

        System.out.println("Consultando a quantidade atual do produto.");
        produto02.consultarQuantidade();

        System.out.println("===== RESUMO FINAL DOS PRODUTOS =====");
        produto01.exibirInformacoes();
        produto02.exibirInformacoes();
    }
}
