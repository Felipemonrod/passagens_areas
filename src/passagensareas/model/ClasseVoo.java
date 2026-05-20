package passagensareas.model;

public enum ClasseVoo {

    PRIMEIRA_CLASSE("1ª Classe"),
    EXECUTIVA("Executiva"),
    ECONOMICA("Econômica");

    private final String descricao;

    ClasseVoo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}
