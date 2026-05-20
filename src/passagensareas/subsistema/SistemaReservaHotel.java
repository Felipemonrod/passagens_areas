package passagensareas.subsistema;

import passagensareas.model.TipoQuartoHotel;

/*
 * Subsistema de reserva de hotel.
 *
 * Preço por pessoa por diária:
 *   Simples             = R$ 200,00
 *   Executivo           = 150% a mais que o Simples    → R$ 200 × 2,5 = R$ 500,00
 *   Suíte Presidencial  = 300% a mais que o Executivo  → R$ 500 × 4,0 = R$ 2.000,00
 */
public class SistemaReservaHotel {

    private static final double PRECO_SIMPLES   = 200.00;
    private static final double PRECO_EXECUTIVO = PRECO_SIMPLES   * 2.5;  // 150% a mais
    private static final double PRECO_SUITE     = PRECO_EXECUTIVO * 4.0;  // 300% a mais

    public double calcularPrecoPorPessoaPorNoite(TipoQuartoHotel tipo) {
        switch (tipo) {
            case SIMPLES:             return PRECO_SIMPLES;
            case EXECUTIVO:           return PRECO_EXECUTIVO;
            case SUITE_PRESIDENCIAL:  return PRECO_SUITE;
            default: throw new IllegalArgumentException("Tipo de quarto inválido.");
        }
    }

    public double calcularPrecoTotal(TipoQuartoHotel tipo, int numeroPessoas, int numeroDiarias) {
        return calcularPrecoPorPessoaPorNoite(tipo) * numeroPessoas * numeroDiarias;
    }

    public String gerarResumoReserva(TipoQuartoHotel tipo, int numeroPessoas, int numeroDiarias) {
        double precoPorPessoa = calcularPrecoPorPessoaPorNoite(tipo);
        double total          = calcularPrecoTotal(tipo, numeroPessoas, numeroDiarias);

        return String.format("Quarto %s | %d pessoa(s) × %d diária(s) | R$ %.2f/pessoa/noite | Total: R$ %.2f",
                tipo.getDescricao(), numeroPessoas, numeroDiarias, precoPorPessoa, total);
    }
}
