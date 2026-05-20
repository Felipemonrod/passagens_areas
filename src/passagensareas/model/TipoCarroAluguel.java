package passagensareas.model;

public enum TipoCarroAluguel {

    ECONOMICO("Econômico"),
    EXECUTIVO("Executivo"),
    LUXO("Luxo");

    private final String descricao;

    TipoCarroAluguel(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}
