package Funcionario;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeFuncionariosHoristas {

    public List<FuncionarioHorista> lerFuncionarios(String nomeArquivo) {
        List<FuncionarioHorista> funcionarios = new ArrayList<>();

        try {
            BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo));
            String linha = leitor.readLine();

            while (linha != null) {
                String[] partes = linha.split("###");
                String nome = partes[0];
                String cpf = partes[1];
                String dataNascimento = partes[2];
                double valorHora = Double.parseDouble(partes[3]);
                int horasTrabalhadas = Integer.parseInt(partes[4]);

                FuncionarioHorista f = new FuncionarioHorista(nome, cpf, dataNascimento, valorHora, horasTrabalhadas);
                funcionarios.add(f);

                linha = leitor.readLine();
            }

            leitor.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        return funcionarios;
    }

    public void gravarFuncionarios(String nomeArquivo, List<FuncionarioHorista> funcionarios) {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(nomeArquivo));

            for (FuncionarioHorista f : funcionarios) {
                String linha = f.getNome() + "###" + f.getCpf() + "###" + f.getDataNascimento()
                        + "###" + f.getValorHora() + "###" + f.getHorasTrabalhadas();
                escritor.write(linha);
                escritor.newLine();
            }

            escritor.close();
        } catch (IOException e) {
            System.out.println("Erro ao gravar o arquivo: " + e.getMessage());
        }
    }
}