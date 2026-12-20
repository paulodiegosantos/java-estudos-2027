package operacoes.string;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] nomes = new String[2];

        String novoNome;

        int contador = 0;

        while(contador < 2){
            System.out.print("Informe o [0" + (contador+1) + "] nome: ");
            novoNome = entrada.nextLine();

            if(!novoNome.isBlank()){
                nomes[contador] = novoNome.trim();
                contador++;
            }else{
                System.out.println("Nome inválido!\nDigite um novo nome.\n\n");
            }
        }

        for(int i = 0; i < nomes.length; i++){
            System.out.println("O nome [" + (i+1) + "] tem " + nomes[i].length() + " letras.");
        }

        System.out.print("Informe um nome para pesquisarmos se é igual aos que foram digitados usando equals.\nNome: ");

        String pesquisaNome = entrada.nextLine().trim();
        boolean resultadoPesquisa = false;

        for(int i = 0; i < nomes.length; i++){
            if(nomes[i].toLowerCase().equals(pesquisaNome.toLowerCase())){
                System.out.println("O nome que você digitou se encontra na base de dados no index " + i);
                resultadoPesquisa = true;
            }
        }

        if(!resultadoPesquisa){
            System.out.println("O nome que você digitou não foi encontrado.");
        }

        System.out.print("Informe um nome para pesquisarmos se é igual aos que foram digitados usando equals ignore.\nNome: ");

        resultadoPesquisa = false;

        pesquisaNome = entrada.nextLine().trim();

        for(int i = 0; i < nomes.length; i++){
            if(nomes[i].equalsIgnoreCase(pesquisaNome)){
                System.out.println("O nome que você digitou se encontra na base de dados no index " + i);
                resultadoPesquisa = true;
            }
        }

        if(!resultadoPesquisa){
            System.out.println("O nome que você digitou não foi encontrado.");
        }

        System.out.println("Será exibido agora o primeiro caractere de cada nome.");

        for(int i = 0; i < nomes.length; i++){
            System.out.println("O primeiro caractere do nome no index " + i + " é : " + nomes[i].charAt(0));
        }

    }
}
