package Funcionario;

public class FuncionarioHorista extends Funcionario {
    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioHorista(String nome,String cpf, String dataNascimento, double valorHora, int horasTrabalhadas){
        super(nome, cpf, dataNascimento);
        this.valorHora=valorHora;
        this.horasTrabalhadas=horasTrabalhadas;
    }
    public double getValorHora() {
        return this.valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public int getHorasTrabalhadas() {
        return this.horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
    public double calcularSalario(){
        return this.valorHora*this.horasTrabalhadas;
    }
    public String toString(){
        return super.toString() + " | Valor/hora: " + this.valorHora
                + " | Horas: " + this.horasTrabalhadas
                + " | Salário: " + calcularSalario();
    }
}
