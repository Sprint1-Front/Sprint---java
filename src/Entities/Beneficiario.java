package Entities;


import java.time.LocalDateTime;

public class Beneficiario extends Pessoa{

    public Beneficiario(String nome, String telefone, String documento, int cpf, String assunto, String email, LocalDateTime dataFechamento, LocalDateTime dataAbertura) {
        super(nome, telefone, documento, cpf, assunto, email, dataFechamento, dataAbertura);
    }

}
