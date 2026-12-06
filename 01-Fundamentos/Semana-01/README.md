# Semana 01 — Ambiente Java e fundamentos

## Conteúdo estudado
- JDK, JRE e JVM.
- Variáveis e tipos de dados.
- Operadores
- Condicionais

## Exercícios realizados

| Exercício                                                                           | Descrição                                                                                                                                                                                                                                                                                                         |
|-------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [imprimir.dados](Exercicios/imprimir/dados/Main.java)                               | Projete inicial para relembrar as **sintaxes básicas do Java** que consiste em receber informações de um profissional (nome, idade e objetivo profissional), cria a instancia da classe e exibe as informações do objeto no console                                                                               | 
| [cadastrar.funcionario](./Exercicios/cadastrar/funcionario/Main.java)               | Projeto desenvolvido com o intuito de fixar os conteúdos de **tipos de variáveis**. O mesmo consiste em receber informações de um funcionário (nome, idade, salário, cargo e situação (true/false)), cria a instancia da classe e exibe as informações do objeto no console                                       | 
| [evoluir.cadastro.funcionario](./Exercicios/evoluir/cadastro/funcionario/Main.java) | Uma evolução do projeto *cadastrar.funcionario* com o objetivo de consolidador o conteúdo **operadores**, indo desde operadores aritméticos a lógicos. Para isso foram feitos as implementações de metados para consulta de salario, reajuste e impressão de uma relatório (no console) dos dados do funcionario. |Concluído  |
| [menu.gestao.funcionario](./Exercicios/menu/gestao/funcionario/Main.java)           | Menu interativo via console para que o usuário possa selecionar os tipos de ações que o programa deve executar em relação ao funcionario. O projeto foi feito com o intuito de consolidar os conhecimentos de **condionais**                                                                                      | 
| [calcular.folha](./Exercicios/calcular/folha/Main.java)                             | Projeto final da primeira semana que visa unir os conhecimentos aprendidos. O projeto consiste em implementar a função calcular folha na classe funcionario para imprimir os aumentos, descontos e salario liquido final do funcionario, sabendo assim os encargos da empresa para com o mesmo                    |

## Aprendizados
Relembrei os conteúdos básicos e essenciasi da linguagem Java, tipos de variáveis, operadores, criação de condicionais e menus interativos. O essencial e presente em toda linguagem de programação, independente da mudança da sintaxe da mesma.

## Dificuldades encontradas
Houve um momento de dúvida no momento de definir se a classe funcionario deveria ter tratamento de valores 0 na chamada de seus metodos, mas em vista das regras de negocio consideradas não permitirem valores igual ou menos que zero (essa implementação não foi feita, mas considera-se uma regra de negocio implicita), optei por não levar esse tratamento no momento.