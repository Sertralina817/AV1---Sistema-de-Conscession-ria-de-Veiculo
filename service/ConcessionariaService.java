package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class ConcessionariaService {
    private List<Veiculo> veiculos = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private List<Venda> vendas = new ArrayList<>();

    public void adicionarVeiculo(Veiculo v) { veiculos.add(v); }
    public List<Veiculo> getVeiculos() { return veiculos; }

    public Veiculo buscarVeiculo(int index) {
        if (index < 0 || index >= veiculos.size()) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        return veiculos.get(index);
    }

    public void removerVeiculo(int index) {
        if (index < 0 || index >= veiculos.size()) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        veiculos.remove(index);
    }

    public void adicionarCliente(Cliente c) { clientes.add(c); }
    public List<Cliente> getClientes() { return clientes; }

    public Cliente buscarCliente(int index) {
        if (index < 0 || index >= clientes.size()) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        return clientes.get(index);
    }

    public void removerCliente(int index) {
        if (index < 0 || index >= clientes.size()) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        clientes.remove(index);
    }

    // Vendas
    public void realizarVenda(int indexCliente, int indexVeiculo) {
        Cliente c = buscarCliente(indexCliente);
        Veiculo v = buscarVeiculo(indexVeiculo);
        if (!v.getStatus().equalsIgnoreCase("disponível")) {
            throw new IllegalStateException("Veículo não está disponível para venda.");
        }
        vendas.add(new Venda(c, v));
    }

    public List<Venda> getVendas() { return vendas; }
}