package Funcionario;
import java.util.Objects;
public abstract class Funcionario {
    private String nome;
    private String cpf;
    private String dataNascimento;

    public Funcionario(String nome, String cpf, String dataNascimento){
        this.nome=nome;
        this.cpf=cpf;
        this.dataNascimento=dataNascimento;
    }
    public String getNome(){
        return this.nome;
    }
    public String getCpf(){
        return this.cpf;
    }
    public String getDataNascimento(){
        return this.dataNascimento;
    }
    public void setNome(String novoNome){
        this.nome=novoNome;
    }
    public void setCpf(String novoCpf){
        this.cpf=novoCpf;
    }
    public void setDataNascimento(String novaDataNascimento){
        this.dataNascimento=novaDataNascimento;
    }
    public String toString(){
        return "O funcionario "+getNome()+" de CPF "+getCpf()+" nascido em "+getDataNascimento();
    }
    public abstract double calcularSalario();
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Funcionario)) {
            return false;
        }
        Funcionario outro = (Funcionario) o;
        return Objects.equals(this.cpf, outro.cpf);
    }
    public int hashCode(){
        return Objects.hash(this.cpf);
    }
}
