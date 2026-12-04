package model;

import exception.AnoInvalidoException;

public abstract class Veiculo {
    private String modelo;
    private String fabricante;
    private int anoFabricacao;
    private String status; // "disponível" ou "vendido"

    public Veiculo(String modelo, String fabricante, int anoFabricacao) {
        if (anoFabricacao > 2027) {
            throw new AnoInvalidoException("Ano de fabricação não pode ser maior que 2027.");
        }
        if (anoFabricacao < 1900) {
            throw new AnoInvalidoException("Ano de fabricação inválido.");
        }
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.anoFabricacao = anoFabricacao;
        this.status = "disponível";
    }

    
    public String getModelo() { return modelo; }
    public String getFabricante() { return fabricante; }
    public int getAnoFabricacao() { return anoFabricacao; }
    public String getStatus() { return status; }


    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
    public void setAnoFabricacao(int anoFabricacao) {
        if (anoFabricacao > 2027) {
            throw new AnoInvalidoException("Ano de fabricação não pode ser maior que 2027.");
        }
        this.anoFabricacao = anoFabricacao;
    }
    public void setStatus(String status) { this.status = status; }

   
    public abstract String exibirInfo();
}