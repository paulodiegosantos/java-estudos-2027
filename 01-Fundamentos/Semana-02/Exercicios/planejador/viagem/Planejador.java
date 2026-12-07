package planejador.viagem;

public class Planejador {

    int qtdDiasViagem;
    int qtdViajantes;
    double custoDiaHospedagem;
    double custoDiaAlimentacaoPessoa;
    double custoTotalTransporte;
    double orcamentoViagem;

    public Planejador(int qtdDiasViagem, int qtdViajantes, double custoDiaHospedagem, double custoDiaAlimentacaoPessoa, double custoTotalTransporte, double orcamentoViagem){
        this.qtdDiasViagem = qtdDiasViagem;
        this.qtdViajantes = qtdViajantes;
        this.custoDiaHospedagem = custoDiaHospedagem;
        this.custoDiaAlimentacaoPessoa = custoDiaAlimentacaoPessoa;
        this.custoTotalTransporte = custoTotalTransporte;
        this.orcamentoViagem = orcamentoViagem;
    }

    public double calcularHospedagem(){
        return this.qtdDiasViagem * this.custoDiaHospedagem * this.qtdViajantes;
    };

    public double calcularAlimentacao(){
        return this.qtdDiasViagem * this.custoDiaAlimentacaoPessoa * this.qtdViajantes;
    };

    public double getCustoTotalTransporte() {
        return this.custoTotalTransporte;
    }

    public double calcularTransportePorPessoa(){
        return getCustoTotalTransporte() / this.qtdViajantes;
    }

    public double calcularCustoTotal(){
        return calcularHospedagem() + calcularAlimentacao() + getCustoTotalTransporte();
    };

    public double calcularCustoPorPessoa(){
        return (calcularHospedagem() + calcularAlimentacao() + getCustoTotalTransporte())/this.qtdViajantes;
    };

    public boolean verificarOrcamento(){
        return this.orcamentoViagem >= calcularCustoTotal();
    };

    public void exibirRelatorio(){
        System.out.println("\n\n===== Relatório da viagem =====" +
                "\nCusto total da hospedagem: " + calcularHospedagem() +
                "\nCusto total da alimentação: " + calcularAlimentacao() +
                "\nCusto total do transporte: " + getCustoTotalTransporte() +
                "\nCusto total da viagem: " + calcularCustoTotal() +
                "\nCusto total da viagem por pessoa: " + calcularCustoPorPessoa() +
                "\nOrçamento da viagem: O orçamento disponível " + this.orcamentoViagem + (verificarOrcamento() ? " PERMITE A VIAGEM." : " NÂO PERMITE A VIAGEM.") +
                "\n===============================");
    };
}
