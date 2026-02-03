package br.edu.ifto.devmaranhao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LeituraRetornoBancoBrasil implements LeituraRetorno {
    @Override
    public List<Boleto> lerArquivo(String nomeArquivo) {
        List<Boleto> boletos = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] campos = linha.split(";");
                if (campos.length >= 10) {
                    Boleto boleto = new Boleto(
                            Integer.parseInt(campos[0]),
                            campos[1],
                            LocalDate.parse(campos[2], dateFormatter),
                            LocalDateTime.parse(campos[3], dateTimeFormatter),
                            campos[4],
                            Double.parseDouble(campos[5].replace(",", ".")),
                            Double.parseDouble(campos[6].replace(",", ".")),
                            Double.parseDouble(campos[7].replace(",", ".")),
                            campos[8],
                            campos[9]
                    );
                    boletos.add(boleto);
                } else {
                    System.err.println("Linha Banco do Brasil ignorada devido a formato inválido: " + linha);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo do Banco do Brasil: " + e.getMessage());
        }
        return boletos;
    }
} //
