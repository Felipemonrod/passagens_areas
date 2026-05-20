package passagensareas;

import passagensareas.facade.PacoteViagemFacade;
import passagensareas.model.*;
import passagensareas.subsistema.*;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Instancia os subsistemas e injeta na Facade (padrão do slide)
        SistemaReservaPassagem sistemaPassagem  = new SistemaReservaPassagem();
        SistemaReservaHotel    sistemaHotel     = new SistemaReservaHotel();
        SistemaAluguelCarro    sistemaCarro     = new SistemaAluguelCarro();
        SistemaPagamento       sistemaPagamento = new SistemaPagamento();

        PacoteViagemFacade facade = new PacoteViagemFacade(
                sistemaPassagem, sistemaHotel, sistemaCarro, sistemaPagamento);

        // ─────────────────────────────────────────────────────────────────
        // EXEMPLO 1 — Viajante solo
        //   Assento 15A (Econômica, janela esq.)
        //   Hotel Simples, 5 diárias
        //   Carro Econômico, 5 dias
        //   Pagamento: PIX (10% de desconto)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n>>> EXEMPLO 1: Viajante Solo — PIX <<<\n");

        List<Comprador> compradores1 = Arrays.asList(
                new Comprador("João da Silva", "123.456.789-00", 15, 'A')
        );

        facade.contratarPacote(
                compradores1,
                TipoQuartoHotel.SIMPLES,
                5,
                TipoCarroAluguel.ECONOMICO,
                5,
                FormaPagamento.PIX,
                1
        );

        // ─────────────────────────────────────────────────────────────────
        // EXEMPLO 2 — Casal
        //   Assentos 5A e 5F (Executiva, janelas)
        //   Hotel Executivo, 7 diárias
        //   Carro Executivo, 7 dias
        //   Pagamento: Crédito em 6x
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n>>> EXEMPLO 2: Casal — Crédito 6x <<<\n");

        List<Comprador> compradores2 = Arrays.asList(
                new Comprador("Maria de Souza", "987.654.321-00", 5, 'A'),
                new Comprador("Carlos de Souza", "111.222.333-44", 5, 'F')
        );

        facade.contratarPacote(
                compradores2,
                TipoQuartoHotel.EXECUTIVO,
                7,
                TipoCarroAluguel.EXECUTIVO,
                7,
                FormaPagamento.CREDITO,
                6
        );

        // ─────────────────────────────────────────────────────────────────
        // EXEMPLO 3 — Família VIP
        //   Assentos 1A, 1F e 1C (1ª Classe)
        //   Suíte Presidencial, 10 diárias
        //   Carro de Luxo, 10 dias
        //   Pagamento: Boleto (5% de desconto)
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n>>> EXEMPLO 3: Família VIP — Boleto <<<\n");

        List<Comprador> compradores3 = Arrays.asList(
                new Comprador("Ana Pereira",     "555.666.777-88", 1, 'A'),
                new Comprador("Roberto Pereira", "444.555.666-77", 1, 'F'),
                new Comprador("Lucas Pereira",   "333.444.555-66", 1, 'C')
        );

        facade.contratarPacote(
                compradores3,
                TipoQuartoHotel.SUITE_PRESIDENCIAL,
                10,
                TipoCarroAluguel.LUXO,
                10,
                FormaPagamento.BOLETO,
                1
        );

        // ─────────────────────────────────────────────────────────────────
        // EXEMPLO 4 — Viajante solo, pagamento no Débito
        //   Assento 4D (Executiva, corredor dir.)
        //   Hotel Executivo, 3 diárias
        //   Carro Executivo, 3 dias
        // ─────────────────────────────────────────────────────────────────
        System.out.println("\n>>> EXEMPLO 4: Viajante Solo — Débito <<<\n");

        List<Comprador> compradores4 = Arrays.asList(
                new Comprador("Fernanda Lima", "222.333.444-55", 4, 'D')
        );

        facade.contratarPacote(
                compradores4,
                TipoQuartoHotel.EXECUTIVO,
                3,
                TipoCarroAluguel.EXECUTIVO,
                3,
                FormaPagamento.DEBITO,
                1
        );
    }
}
