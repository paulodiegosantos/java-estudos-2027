package sistema.gerenciamento.funcionarios;

/*
Crie uma classe que herde de Funcionario.
- Atributos: valorHora e horasTrabalhadas.
- Construtor para inicializar todos os atributos.
- Sobrescreva calcularRemuneracao().
 */

public class FuncionarioHorista extends Funcionario{
    private double valorHora;
    private double horasTrabalhadas;

    public FuncionarioHorista(String nome, String matricula, double valorHora, double horasTrabalhadas){
        super(nome, matricula);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularRemuneracao(){
        return valorHora * horasTrabalhadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
}
