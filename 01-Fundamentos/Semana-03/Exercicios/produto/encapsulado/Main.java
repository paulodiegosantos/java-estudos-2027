package produto.encapsulado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        ProdutoRefaturado produto01 = new ProdutoRefaturado();
        ProdutoRefaturado produto02 = new ProdutoRefaturado("B", 30, 10);

        /*
        1. Criar três produtos, utilizando cada um dos três construtores.
        2. Exibir as informações dos produtos.
        3. Atualizar o nome de um produto.
        4. Atualizar o preço de outro.
        5. Atualizar a quantidade de outro.
        6. Tentar cadastrar um preço negativo.
        7. Tentar cadastrar uma quantidade negativa.
        8. Consultar os valores após as tentativas de atualização.
         */

        System.out.println("====== exibição dos dados dos produtos ======");
        produto01.exibirInformacoes();
        produto02.exibirInformacoes();

        System.out.print("\nVamos atualizar o nome do produto [" + produto01.getNome() + "].\nNovo nome: ");
        produto01.setNome(entrada.nextLine());

        System.out.print("\nVamos atualizar o preço do produto [" + produto02.getNome() + "].\nNovo preço: ");
        produto02.setPreco(entrada.nextDouble());

        System.out.print("\nVamos atualizar a quantidade do produto [" + produto02.getNome() + "].\nNova quantidade: ");
        produto02.setQuantidade(entrada.nextDouble());

        // teste de alteração de um preço de produto para um valor negativo
        System.out.print("\nTestando alterar o preço do produto [" + produto02.getNome() + "] para o valor negativo -10\nResultado: ");
        produto02.setPreco(-10);

        // teste de alteração da quantidade de um produto para um valor negativo
        System.out.print("\nTestando alterar a quantidade do produto [" + produto02.getNome() + "] para a quantidade negativa -5\nResultado: ");
        produto02.setQuantidade(-5);

        System.out.println("===== RESUMO FINAL DOS PRODUTOS =====");
        produto01.exibirInformacoes();
        produto02.exibirInformacoes();
    }
}

