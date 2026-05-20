package passagensareas.facade;

import passagensareas.model.Comprador;
import passagensareas.model.FormaPagamento;
import passagensareas.model.TipoCarroAluguel;
import passagensareas.model.TipoQuartoHotel;
import passagensareas.subsistema.SistemaAluguelCarro;
import passagensareas.subsistema.SistemaPagamento;
import passagensareas.subsistema.SistemaReservaHotel;
import passagensareas.subsistema.SistemaReservaPassagem;

import java.util.List;

/*
 * Facade do sistema de venda de pacotes de viagem.
 *
 * Oculta a complexidade dos quatro subsistemas (passagem, hotel, carro e
 * pagamento) e expõe um único método público — contratarPacote — pelo qual
 * o cliente realiza toda a operação sem precisar conhecer os detalhes internos.
 */
public class PacoteViagemFacade {

    protected SistemaReservaPassagem sistemaPassagem;
    protected SistemaReservaHotel    sistemaHotel;
    protected SistemaAluguelCarro    sistemaCarro;
    protected SistemaPagamento       sistemaPagamento;

    public PacoteViagemFacade(
            SistemaReservaPassagem sistemaPassagem,
            SistemaReservaHotel    sistemaHotel,
            SistemaAluguelCarro    sistemaCarro,
            SistemaPagamento       sistemaPagamento) {

        this.sistemaPassagem  = sistemaPassagem;
        this.sistemaHotel     = sistemaHotel;
        this.sistemaCarro     = sistemaCarro;
        this.sistemaPagamento = sistemaPagamento;
    }

    /**
     * Contrata um pacote de viagem completo.
     *
     * @param compradores    lista de viajantes (cada um com seu assento reservado)
     * @param tipoQuarto     tipo do quarto de hotel escolhido
     * @param numeroDiarias  quantidade de diárias no hotel
     * @param tipoCarro      categoria do carro alugado
     * @param numeroDiasCarro quantidade de dias de aluguel
     * @param formaPagamento forma de pagamento escolhida
     * @param numeroParcelas número de parcelas (apenas para crédito; ignorado nas demais)
     */
    public void contratarPacote(
            List<Comprador> compradores,
            TipoQuartoHotel tipoQuarto,
            int             numeroDiarias,
            TipoCarroAluguel tipoCarro,
            int             numeroDiasCarro,
            FormaPagamento  formaPagamento,
            int             numeroParcelas) {

        linha('=', 65);
        System.out.println("         PACOTE DE VIAGEM — COMPROVANTE DE COMPRA");
        linha('=', 65);

        // ── Viajantes e passagens ─────────────────────────────────────
        System.out.println("\n[ VIAJANTES E PASSAGENS ]");
        linha('-', 65);

        double totalPassagens = 0;
        for (int i = 0; i < compradores.size(); i++) {
            Comprador c = compradores.get(i);
            System.out.printf("  Viajante %d:%n", i + 1);
            System.out.printf("    Nome : %s%n", c.getNome());
            System.out.printf("    CPF  : %s%n", c.getCpf());
            System.out.printf("    %s%n", sistemaPassagem.gerarResumoAssento(c));
            totalPassagens += sistemaPassagem.calcularPrecoPorPassageiro(c);
        }
        System.out.printf("%n  Subtotal passagens: R$ %,.2f%n", totalPassagens);

        // ── Hotel ─────────────────────────────────────────────────────
        int numeroPessoas = compradores.size();
        System.out.println("\n[ RESERVA DE HOTEL ]");
        linha('-', 65);
        System.out.printf("  %s%n", sistemaHotel.gerarResumoReserva(tipoQuarto, numeroPessoas, numeroDiarias));
        double totalHotel = sistemaHotel.calcularPrecoTotal(tipoQuarto, numeroPessoas, numeroDiarias);

        // ── Carro ─────────────────────────────────────────────────────
        System.out.println("\n[ ALUGUEL DE CARRO ]");
        linha('-', 65);
        System.out.printf("  %s%n", sistemaCarro.gerarResumoAluguel(tipoCarro, numeroDiasCarro));
        double totalCarro = sistemaCarro.calcularPrecoTotal(tipoCarro, numeroDiasCarro);

        // ── Resumo financeiro ─────────────────────────────────────────
        double valorBase  = totalPassagens + totalHotel + totalCarro;
        double valorFinal = sistemaPagamento.calcularValorFinal(valorBase, formaPagamento, numeroParcelas);

        System.out.println("\n[ RESUMO FINANCEIRO ]");
        linha('-', 65);
        System.out.printf("  Passagens : R$ %,.2f%n", totalPassagens);
        System.out.printf("  Hotel     : R$ %,.2f%n", totalHotel);
        System.out.printf("  Carro     : R$ %,.2f%n", totalCarro);
        System.out.printf("  Total Bruto: R$ %,.2f%n", valorBase);

        // ── Pagamento ─────────────────────────────────────────────────
        System.out.println("\n[ PAGAMENTO ]");
        linha('-', 65);
        for (String linha : sistemaPagamento.gerarResumo(valorBase, formaPagamento, numeroParcelas).split("\n")) {
            System.out.println("  " + linha);
        }

        // ── Total final ───────────────────────────────────────────────
        System.out.println();
        linha('=', 65);
        System.out.printf("  VALOR FINAL DO PACOTE: R$ %,.2f%n", valorFinal);
        linha('=', 65);
        System.out.println();
    }

    private void linha(char c, int tamanho) {
        System.out.println(String.valueOf(c).repeat(tamanho));
    }
}
