package Funcionario;

import java.util.List;
import java.util.Scanner;

public class ProgramaFuncionarios {

    public static void main(String[] args) {
        String nomeArquivo = "funcionariosHoristas.txt";
        GravadorDeFuncionariosHoristas gravador = new GravadorDeFuncionariosHoristas();
        Scanner leitor = new Scanner(System.in);

        List<FuncionarioHorista> funcionarios = gravador.lerFuncionarios(nomeArquivo);

        System.out.println("=== Funcionarios lidos do arquivo ===");
        for (FuncionarioHorista f : funcionarios) {
            System.out.println(f);
        }

        System.out.println("\n=== Cadastro de novo funcionario horista ===");
        System.out.print("Nome: ");
        String nome = leitor.nextLine();

        System.out.print("CPF: ");
        String cpf = leitor.nextLine();

        System.out.print("Data de nascimento: ");
        String dataNascimento = leitor.nextLine();

        System.out.print("Valor da hora: ");
        double valorHora = Double.parseDouble(leitor.nextLine());

        System.out.print("Horas trabalhadas: ");
        int horasTrabalhadas = Integer.parseInt(leitor.nextLine());

        FuncionarioHorista novoFuncionario = new FuncionarioHorista(
                nome, cpf, dataNascimento, valorHora, horasTrabalhadas
        );
        funcionarios.add(novoFuncionario);

        gravador.gravarFuncionarios(nomeArquivo, funcionarios);
        System.out.println("\nLista atualizada gravada em " + nomeArquivo + "!");

        leitor.close();
    }
}
