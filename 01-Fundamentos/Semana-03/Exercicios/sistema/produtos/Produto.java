package sistema.produtos;

public class Produto {
    String nome;
    double preco;
    double quantidade;

    public Produto(){}

    public Produto(String nome, double preco, double quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    void exibirInformacoes(){
        System.out.println(
                "Nome do produto: " + this.nome +
                "\nPreço do produto: " + this.preco +
                "\nQuantidade do produto: " + this.quantidade + "\n\n"
        );
    }

    void atualizarPreco(double preco){
        this.preco = preco;
        System.out.println("Valor do produto atualizado para R$" + preco);
    }

    void atualizarQuantidade(double quantidade){
        this.quantidade = quantidade;
        System.out.println("Quantidade do produto atualizado para " + quantidade);
    }

    void consultarQuantidade(){
        System.out.println("Quantidade do produto  " + this.quantidade);
    }

}
