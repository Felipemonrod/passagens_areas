package passagensareas.subsistema;

import passagensareas.model.FormaPagamento;

/*
 * Subsistema de pagamento.
 *
 * PIX:     10% de desconto
 * Boleto:   5% de desconto
 * Débito:  sem alteração
 * Crédito: sem juros em 1×; a partir da 2ª parcela, 3,99% por parcela adicional.
 *          Total = valorBase × (1 + 0,0399 × (parcelas - 1))
 */
public class SistemaPagamento {

    private static final double DESCONTO_PIX    = 0.10;
    private static final double DESCONTO_BOLETO = 0.05;
    private static final double JUROS_PARCELA   = 0.0399;

    public double calcularValorFinal(double valorBase, FormaPagamento forma, int numeroParcelas) {
        switch (forma) {
            case PIX:    return valorBase * (1 - DESCONTO_PIX);
            case BOLETO: return valorBase * (1 - DESCONTO_BOLETO);
            case DEBITO: return valorBase;
            case CREDITO:
                if (numeroParcelas <= 1) return valorBase;
                return valorBase * (1 + JUROS_PARCELA * (numeroParcelas - 1));
            default:
                throw new IllegalArgumentException("Forma de pagamento inválida.");
        }
    }

    public String gerarResumo(double valorBase, FormaPagamento forma, int numeroParcelas) {
        double valorFinal = calcularValorFinal(valorBase, forma, numeroParcelas);
        double diferenca  = valorFinal - valorBase;

        StringBuilder sb = new StringBuilder();
        sb.append("Forma de Pagamento: ").append(forma.getDescricao()).append("\n");

        switch (forma) {
            case PIX:
                sb.append(String.format("  Desconto PIX (10%%):     - R$ %,.2f%n", Math.abs(diferenca)));
                break;
            case BOLETO:
                sb.append(String.format("  Desconto Boleto (5%%):   - R$ %,.2f%n", Math.abs(diferenca)));
                break;
            case DEBITO:
                sb.append("  Sem desconto ou acréscimo.\n");
                break;
            case CREDITO:
                if (numeroParcelas <= 1) {
                    sb.append("  1× sem juros — sem acréscimo.\n");
                } else {
                    double valorParcela = valorFinal / numeroParcelas;
                    sb.append(String.format("  Parcelamento: %d× de R$ %,.2f%n", numeroParcelas, valorParcela));
                    sb.append(String.format("  Juros: %.2f%% × %d parcela(s) adicional(is)%n",
                            JUROS_PARCELA * 100, numeroParcelas - 1));
                    sb.append(String.format("  Acréscimo total:        + R$ %,.2f%n", diferenca));
                }
                break;
        }

        sb.append(String.format("  Valor Final:           R$ %,.2f", valorFinal));
        return sb.toString();
    }
}
