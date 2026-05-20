package passagensareas.model;

public enum TipoQuartoHotel {

    SIMPLES("Simples"),
    EXECUTIVO("Executivo"),
    SUITE_PRESIDENCIAL("Suíte Presidencial");

    private final String descricao;

    TipoQuartoHotel(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}
