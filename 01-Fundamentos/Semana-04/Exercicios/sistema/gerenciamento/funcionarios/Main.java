package sistema.gerenciamento.funcionarios;

/*
Você deverá:

3. Percorrer o array com for.
4. Exibir nome, matrícula e remuneração de cada funcionário.
5. Demonstrar que cada objeto executa seu próprio cálculo de remuneração.
 */

import java.util.Scanner;

public class Main {
    public static void main(){
        Scanner entrada = new Scanner(System.in);

        Funcionario funcionarioCLT = new FuncionarioCLT("A", "001",1621);

        Funcionario funcionarioComissionado = new FuncionarioComissionado("B", "002",1621, 10, 5);

        Funcionario funcionarioHorista = new FuncionarioHorista("C", "003", 300, 8);

        Funcionario[] funcionarios = new Funcionario[3];

        funcionarios[0] = funcionarioCLT;
        funcionarios[1] = funcionarioComissionado;
        funcionarios[2] = funcionarioHorista;

        for(int i = 0; i < 3; i++){
            System.out.println("Nome do funcionario: " + funcionarios[i].getNome() +
                    "\nNúmero da matricula: " + funcionarios[i].getMatricula() +
                    "\nRemuneração: " + funcionarios[i].calcularRemuneracao() + "\n\n");
        }

    }
}
