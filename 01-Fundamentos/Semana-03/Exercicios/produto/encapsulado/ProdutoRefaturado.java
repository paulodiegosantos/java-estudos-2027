package produto.encapsulado;

public class ProdutoRefaturado {
    private String nome;
    private double preco;
    private double quantidade;

    public ProdutoRefaturado(){}

    public ProdutoRefaturado(String nome, double preco, double quantidade){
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome.isBlank()){
            System.out.println("Você não informou um nome válido. O nome não foi atualizado.\n");
        }else{
            this.nome = nome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco <= 0){
            System.out.println("Você não informou um preço válido. O preço não foi atualizado.\n");
        }else{
            this.preco = preco;
        }
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        if(quantidade < 0){
            System.out.println("Você não informou uma quantidade válida. A quantidade não foi atualizada.\n");
        }else {
            this.quantidade = quantidade;
        }
    }
}
