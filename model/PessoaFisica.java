package model;

import exception.CpfInvalidoException;

public class PessoaFisica extends Cliente {

    public PessoaFisica(String nome, String cpf, String contato) {
        super(nome, validarCpf(cpf), contato);
    }

    private static String validarCpf(String cpf) {
        String limpo = cpf.replaceAll("[^0-9]", "");
        if (limpo.length() != 11) {
            throw new CpfInvalidoException("CPF deve conter 11 dígitos.");
        }
        return limpo;
    }

    @Override
    public String exibirInfo() {
        return "👤 PESSOA FÍSICA | " + getNome()
                + " | CPF: " + getDocumento()
                + " | Contato: " + getContato();
    }
}