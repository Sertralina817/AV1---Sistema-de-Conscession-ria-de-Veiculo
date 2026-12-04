package model;

public class Utilitario extends Veiculo {
    private double capacidadeCarga; // em kg

    public Utilitario(String modelo, String fabricante, int anoFabricacao, double capacidadeCarga) {
        super(modelo, fabricante, anoFabricacao);
        this.capacidadeCarga = capacidadeCarga;
    }

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    @Override
    public String exibirInfo() {
        return " UTILITÁRIO | " + getModelo() + " - " + getFabricante()
                + " | Ano: " + getAnoFabricacao()
                + " | Carga: " + capacidadeCarga + "kg"
                + " | Status: " + getStatus();
    }
}
