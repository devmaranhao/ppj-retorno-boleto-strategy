package br.edu.ifto.devmaranhao;

public class Main {
    public static void main(String[] args) {
        // Cenário 1: Processando arquivo do Banco do Brasil
        LeituraRetorno leituraBB = new LeituraRetornoBancoBrasil();
        ProcessarBoletos processadorBB = new ProcessarBoletos(leituraBB);
        processadorBB.processar("arquivo_banco_brasil.txt");

        System.out.println("\n----------------------------------\n");

        // Cenário 2: Processando arquivo do Bradesco
        LeituraRetorno leituraBradesco = new LeituraRetornoBradesco();
        ProcessarBoletos processadorBradesco = new ProcessarBoletos(leituraBradesco);
        processadorBradesco.processar("arquivo_bradesco.txt");

    }
} // class principal