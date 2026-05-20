package passagensareas.model;

public class Comprador {

    private String nome;
    private String cpf;
    private int fileiraAssento;
    private char colunaAssento;

    public Comprador(String nome, String cpf, int fileiraAssento, char colunaAssento) {
        this.nome = nome;
        this.cpf = cpf;
        this.fileiraAssento = fileiraAssento;
        this.colunaAssento = Character.toUpperCase(colunaAssento);
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public int getFileiraAssento() { return fileiraAssento; }
    public char getColunaAssento() { return colunaAssento; }
}
