package sistema.analise.numerica;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        int quantidadeNumeros;

        System.out.print("Digite a quantidade de número que deseja informar\nQuantidade: ");
        quantidadeNumeros = entrada.nextInt();

        if(quantidadeNumeros < 0){
            System.out.print("Você informou uma quantidade inválida!");
        }else if(quantidadeNumeros == 0){
            System.out.print("Você informou a quantidade \"0\", logo o programa não será iniciado.");
        }else{
            int qtdPares = 0;
            int qtdImpares = 0;
            int qtdPositivos = 0;
            int qtdNegativos = 0;
            int qtdZeros = 0;
            double somaNumeros = 0;
            double mediaAritmetica = 0;
            int maiorNumero = 0;
            int menorNumero = 0;
            int numeroInformado;

            System.out.print("Agora informe os números em ordem.");
            for(int i = 1; i <= quantidadeNumeros; i++){
                System.out.print("\nInforme o [" + i + "] número: ");
                numeroInformado = entrada.nextInt();

                System.out.println("Tabuada do número informado até a de 10");
                for(int e = 1; e <= 10; e++){
                    System.out.println(numeroInformado + " x " + e + " = " + (numeroInformado * e));
                }

                if(numeroInformado%2 == 0){
                    qtdPares++;
                }else{
                    qtdImpares++;
                }

                if(numeroInformado > 0){
                    qtdPositivos++;
                }else if (numeroInformado == 0){
                    qtdZeros++;
                }else{
                    qtdNegativos++;
                }

                if(numeroInformado > maiorNumero){
                    maiorNumero = numeroInformado;
                }

                if(numeroInformado < menorNumero){
                    menorNumero = numeroInformado;
                }

                somaNumeros += numeroInformado;

            }

            mediaAritmetica = somaNumeros/quantidadeNumeros;

            System.out.println(
                    "===== relatório dos resultados =====" +
                    "\nQuantidade de números pares: " + qtdPares +
                    "\nQuantidade de números ímpares: " + qtdImpares +
                    "\nQuantidade de números positivos: " + qtdPositivos +
                    "\nQuantidade de números negativos: " + qtdNegativos +
                    "\nQuantidade de zeros: " + qtdZeros +
                    "\nSoma de todos os números: " + somaNumeros +
                    "\nMédia aritmética:" + mediaAritmetica +
                    "\nMaior número informado: " + maiorNumero +
                    "\nMenor número informado: " + menorNumero
            );


        }
    }
}
