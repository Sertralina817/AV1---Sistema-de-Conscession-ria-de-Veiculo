package model;

import exception.CpfInvalidoException;

public class PessoaJuridica extends Cliente {

    public PessoaJuridica(String nome, String cnpj, String contato) {
        super(nome, validarCnpj(cnpj), contato);
    }

    private static String validarCnpj(String cnpj) {
        String limpo = cnpj.replaceAll("[^0-9]", "");
        if (limpo.length() != 14) {
            throw new CpfInvalidoException("CNPJ deve conter 14 dígitos.");
        }
        return limpo;
    }

    @Override
    public String exibirInfo() {
        return " PESSOA JURÍDICA | " + getNome()
                + " | CNPJ: " + getDocumento()
                + " | Contato: " + getContato();
    }
}
