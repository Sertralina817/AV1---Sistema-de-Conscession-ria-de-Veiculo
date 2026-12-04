package model;

public class Moto extends Veiculo {
    private int cilindradas;

    public Moto(String modelo, String fabricante, int anoFabricacao, int cilindradas) {
        super(modelo, fabricante, anoFabricacao);
        this.cilindradas = cilindradas;
    }

    public int getCilindradas() { return cilindradas; }
    public void setCilindradas(int cilindradas) { this.cilindradas = cilindradas; }

    @Override
    public String exibirInfo() {
        return "🏍️ MOTO | " + getModelo() + " - " + getFabricante()
                + " | Ano: " + getAnoFabricacao()
                + " | Cilindradas: " + cilindradas
                + " | Status: " + getStatus();
    }
}