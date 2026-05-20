package passagensareas.subsistema;

import passagensareas.model.TipoCarroAluguel;

/*
 * Subsistema de aluguel de carro.
 *
 * Preço por diária:
 *   Econômico  = R$ 150,00
 *   Executivo  = 100% a mais que o Econômico  → R$ 150 × 2 = R$ 300,00
 *   Luxo       = 100% a mais que o Executivo  → R$ 300 × 2 = R$ 600,00
 */
public class SistemaAluguelCarro {

    private static final double PRECO_ECONOMICO = 150.00;
    private static final double PRECO_EXECUTIVO = PRECO_ECONOMICO * 2.0;  // 100% a mais
    private static final double PRECO_LUXO      = PRECO_EXECUTIVO * 2.0;  // 100% a mais

    public double calcularPrecoPorDia(TipoCarroAluguel tipo) {
        switch (tipo) {
            case ECONOMICO: return PRECO_ECONOMICO;
            case EXECUTIVO: return PRECO_EXECUTIVO;
            case LUXO:      return PRECO_LUXO;
            default: throw new IllegalArgumentException("Tipo de carro inválido.");
        }
    }

    public double calcularPrecoTotal(TipoCarroAluguel tipo, int numeroDias) {
        return calcularPrecoPorDia(tipo) * numeroDias;
    }

    public String gerarResumoAluguel(TipoCarroAluguel tipo, int numeroDias) {
        double precoPorDia = calcularPrecoPorDia(tipo);
        double total       = calcularPrecoTotal(tipo, numeroDias);

        return String.format("Carro %s | %d dia(s) | R$ %.2f/dia | Total: R$ %.2f",
                tipo.getDescricao(), numeroDias, precoPorDia, total);
    }
}
