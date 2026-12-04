package model;

public abstract class Cliente {
    private String nome;
    private String documento;
    private String contato;

    public Cliente(String nome, String documento, String contato) {
        this.nome = nome;
        this.documento = documento;
        this.contato = contato;
    }

    public String getNome() { return nome; }
    public String getDocumento() { return documento; }
    public String getContato() { return contato; }

    public void setNome(String nome) { this.nome = nome; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setContato(String contato) { this.contato = contato; }

    public abstract String exibirInfo();
}