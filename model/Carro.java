package model;

public class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String modelo, String fabricante, int anoFabricacao, int numeroPortas) {
        super(modelo, fabricante, anoFabricacao);
        this.numeroPortas = numeroPortas;
    }

    public int getNumeroPortas() { return numeroPortas; }
    public void setNumeroPortas(int numeroPortas) { this.numeroPortas = numeroPortas; }

    @Override
    public String exibirInfo() {
        return "CARROS | " + getModelo() + " - " + getFabricante()
                + " | Ano: " + getAnoFabricacao()
                + " | Portas: " + numeroPortas
                + " | Status: " + getStatus();
    }
}