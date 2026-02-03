package br.edu.ifto.devmaranhao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class LeituraRetornoBradesco implements LeituraRetorno {
    @Override
    public List<Boleto> lerArquivo(String nomeArquivo) {
        List<Boleto> boletos = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String linhaLimpa = linha.trim();
                String[] campos = linhaLimpa.split("\\s+");

                System.out.println("Linha: " + linhaLimpa);
                for (int i = 0; i < campos.length; i++) {
                    System.out.println("Campo [" + i + "]: \"" + campos[i] + "\"");
                }

                if (campos.length >= 10) {
                    String dataPagamentoStr = campos[5] + " " + campos[6]; // Concatena data e hora
                    LocalDateTime dataPagamento = null;
                    try {
                        dataPagamento = LocalDateTime.parse(dataPagamentoStr, dateTimeFormatter);
                    } catch (DateTimeParseException e) {
                        System.err.println("Erro ao parsear data/hora do Bradesco: \"" + dataPagamentoStr + "\"");
                        throw e;
                    }

                    Boleto boleto = new Boleto(
                            Integer.parseInt(campos[0]),
                            campos[1],
                            LocalDate.parse(campos[4], dateFormatter),
                            dataPagamento,
                            campos[7], // CPF agora está no índice 7
                            Double.parseDouble(campos[8].replace(",", ".")),
                            Double.parseDouble(campos[9].replace(",", ".")),
                            Double.parseDouble(campos[10].replace(",", ".")), // Juros agora está no índice 10
                            campos[2],
                            campos[3]
                    );
                    boletos.add(boleto);
                } else {
                    System.err.println("Linha do Bradesco ignorada devido a formato inválido: " + linha);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo do Bradesco: " + e.getMessage());
        }
        return boletos;
    }
} //