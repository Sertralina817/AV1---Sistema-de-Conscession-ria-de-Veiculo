package model;

import java.time.LocalDate;

public class Venda {
    private Cliente cliente;
    private Veiculo veiculo;
    private LocalDate data;

    public Venda(Cliente cliente, Veiculo veiculo) {
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.data = LocalDate.now();
        this.veiculo.setStatus("vendido");
    }

    public Cliente getCliente() { return cliente; }
    public Veiculo getVeiculo() { return veiculo; }
    public LocalDate getData() { return data; }

    public String exibirInfo() {
        return " VENDA | Data: " + data
                + "\n   Cliente: " + cliente.getNome()
                + "\n   Veículo: " + veiculo.getModelo() + " (" + veiculo.getFabricante() + ")";
    }
}