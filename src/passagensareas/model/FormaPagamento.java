package passagensareas.model;

public enum FormaPagamento {

    PIX("PIX"),
    BOLETO("Boleto"),
    DEBITO("Débito"),
    CREDITO("Crédito");

    private final String descricao;

    FormaPagamento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}
