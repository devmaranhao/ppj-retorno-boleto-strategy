package br.edu.ifto.devmaranhao;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Boleto {
    private int id;
    private String codBanco;
    private LocalDate dataVencimento;
    private LocalDateTime dataPagamento;
    private String cpfCliente;
    private double valor;
    private double multa;
    private double juros;
    private String agencia;
    private String contaBancaria;

    // Construtor
    public Boleto(int id, String codBanco, LocalDate dataVencimento, LocalDateTime dataPagamento, String cpfCliente, double valor, double multa, double juros, String agencia, String contaBancaria) {
        this.id = id;
        this.codBanco = codBanco;
        this.dataVencimento = dataVencimento;
        this.dataPagamento = dataPagamento;
        this.cpfCliente = cpfCliente;
        this.valor = valor;
        this.multa = multa;
        this.juros = juros;
        this.agencia = agencia;
        this.contaBancaria = contaBancaria;
    }

    // Getters (omiti para brevidade)
    public int getId() {
        return id;
    }

    public String getCodBanco() {
        return codBanco;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public double getValor() {
        return valor;
    }

    public double getMulta() {
        return multa;
    }

    public double getJuros() {
        return juros;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getContaBancaria() {
        return contaBancaria;
    }

    @Override
    public String toString() {
        return "Boleto{" +
                "id=" + id +
                ", codBanco='" + codBanco + '\'' +
                ", dataVencimento=" + dataVencimento +
                ", dataPagamento=" + dataPagamento +
                ", cpfCliente='" + cpfCliente + '\'' +
                ", valor=" + valor +
                ", multa=" + multa +
                ", juros=" + juros +
                ", agencia='" + agencia + '\'' +
                ", contaBancaria='" + contaBancaria + '\'' +
                '}';
    }
} //
