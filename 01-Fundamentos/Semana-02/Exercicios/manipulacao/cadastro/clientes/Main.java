package manipulacao.cadastro.clientes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        /*
        1. Criar um array capaz de armazenar cinco clientes.
        2. Solicitar os nomes pelo teclado.
        3. Armazenar cada cliente em uma posição.
        4. Ao finalizar, exibir todos os clientes cadastrados.
        */

        String[] clientes = new String[5];

        System.out.println("Informe o nome de cinco clientes.");

        // Salvamento dos clientes
        for(int i = 0; i < clientes.length; i++){
            System.out.print("Informe o nome do [" + (i+1) + "] cliente: ");
            clientes[i] = entrada.nextLine();
        }

        // impressão dos clientes salvos
        for(int i = 0; i < clientes.length; i++){
            System.out.println("Cliente " + (i+1) + " -> " + clientes[i]);
        }

        boolean listaAtualizada = false;

        System.out.print("Informe o nome de um cliente para pesquisarmos e atualizarmos o nome dele.\nNome atual do cliente: ");
        String pesquisaCliente = entrada.nextLine();

        for(int i = 0; i < clientes.length; i++){
            if(clientes[i] != null && clientes[i].equalsIgnoreCase(pesquisaCliente)){
                System.out.println("Cliente [" + clientes[i] + "] encontrado!");

                System.out.print("Iremos agora atualizar o nome do cliente que pesquisamos. Qual o novo nome do cliente?\nNovo nome: ");
                clientes[i] = entrada.nextLine();

                System.out.println("Nome do cliente atualizado para [" + clientes[i] + "]");
                listaAtualizada = true;
                break;
            }
        }

        if(listaAtualizada){
            // impressão dos clientes após atualizar
            System.out.println("Liste de clientes atuis:");

            for(int i = 0; i < clientes.length; i++){
                System.out.println("Cliente " + (i+1) + " -> " + clientes[i]);
            }
        }else{
            System.out.println("Cliente [" + pesquisaCliente + "] NÂO encontrado!\nNão foi possível atualizar os valores da lista.");
        }

    }
}
