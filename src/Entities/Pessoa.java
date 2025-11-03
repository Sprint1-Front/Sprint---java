package Entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

public abstract class Pessoa {
    private String nome;
    private String telefone;
    private String documento;
    private int cpf;
    private String assunto;
    private String email;
    private LocalDateTime dataFechamento;
    private LocalDateTime dataAbertura;

    public Pessoa(String nome, String telefone, String documento, int cpf, String assunto, String email, LocalDateTime dataFechamento, LocalDateTime dataAbertura) {
        this.nome = nome;
        this.telefone = telefone;
        this.documento = documento;
        this.cpf = cpf;
        this.assunto = assunto;
        this.email = email;
        this.dataFechamento = dataFechamento;
        this.dataAbertura = dataAbertura;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public int getCpf() {
        return cpf;
    }

    public void setCpf(int cpf) {
        this.cpf = cpf;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDateTime dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
}