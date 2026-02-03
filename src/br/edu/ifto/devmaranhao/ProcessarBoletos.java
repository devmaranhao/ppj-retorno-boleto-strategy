package br.edu.ifto.devmaranhao;

import java.util.List;

public class ProcessarBoletos {
    private LeituraRetorno leituraRetorno;

    // Injeção da estratégia no construtor
    public ProcessarBoletos(LeituraRetorno leituraRetorno) {
        this.leituraRetorno = leituraRetorno;
    }

    public List<Boleto> processar(String nomeArquivo) {
        System.out.println("Processando o arquivo: " + nomeArquivo);
        List<Boleto> boletos = leituraRetorno.lerArquivo(nomeArquivo);
        boletos.forEach(System.out::println);
        return boletos;
    }

    // Método para alterar a estratégia em tempo de execução (opcional)
    public void setLeituraRetorno(LeituraRetorno leituraRetorno) {
        this.leituraRetorno = leituraRetorno;
    }
} //
