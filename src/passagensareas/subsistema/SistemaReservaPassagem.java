package passagensareas.subsistema;

import passagensareas.model.ClasseVoo;
import passagensareas.model.Comprador;

/*
 * Subsistema responsável por reservas de passagens, determinação de classe
 * e posição do assento, e cálculo do preço por passageiro.
 *
 * Regras de preço:
 *   Econômica  = R$ 500,00
 *   Executiva  = 250% a mais que a Econômica  → R$ 500 × 3,5 = R$ 1.750,00
 *   1ª Classe  = 150% a mais que a Executiva  → R$ 1.750 × 2,5 = R$ 4.375,00
 *
 * Fileiras:  1–3  → 1ª Classe | 4–8 → Executiva | 9–32 → Econômica
 * Colunas:   A (janela esq) | B (meio esq) | C (corredor esq)
 *            D (corredor dir) | E (meio dir) | F (janela dir)
 */
public class SistemaReservaPassagem {

    private static final double PRECO_ECONOMICA       = 500.00;
    private static final double PRECO_EXECUTIVA       = PRECO_ECONOMICA * 3.5;   // 250% a mais
    private static final double PRECO_PRIMEIRA_CLASSE = PRECO_EXECUTIVA  * 2.5;  // 150% a mais

    public ClasseVoo determinarClasse(int fileira) {
        if (fileira < 1 || fileira > 32) {
            throw new IllegalArgumentException("Fileira " + fileira + " inválida. Use entre 1 e 32.");
        }
        if (fileira <= 3) return ClasseVoo.PRIMEIRA_CLASSE;
        if (fileira <= 8) return ClasseVoo.EXECUTIVA;
        return ClasseVoo.ECONOMICA;
    }

    public String determinarPosicao(char coluna) {
        switch (Character.toUpperCase(coluna)) {
            case 'A': return "Janela (lado esquerdo)";
            case 'B': return "Meio (lado esquerdo)";
            case 'C': return "Corredor (lado esquerdo)";
            case 'D': return "Corredor (lado direito)";
            case 'E': return "Meio (lado direito)";
            case 'F': return "Janela (lado direito)";
            default:  throw new IllegalArgumentException("Coluna '" + coluna + "' inválida. Use A–F.");
        }
    }

    public double calcularPreco(ClasseVoo classe) {
        switch (classe) {
            case PRIMEIRA_CLASSE: return PRECO_PRIMEIRA_CLASSE;
            case EXECUTIVA:       return PRECO_EXECUTIVA;
            case ECONOMICA:       return PRECO_ECONOMICA;
            default: throw new IllegalArgumentException("Classe inválida.");
        }
    }

    public double calcularPrecoPorPassageiro(Comprador comprador) {
        ClasseVoo classe = determinarClasse(comprador.getFileiraAssento());
        return calcularPreco(classe);
    }

    public String gerarResumoAssento(Comprador comprador) {
        ClasseVoo classe  = determinarClasse(comprador.getFileiraAssento());
        String posicao    = determinarPosicao(comprador.getColunaAssento());
        double preco      = calcularPreco(classe);

        return String.format("Assento %d%c | Classe: %s | Posição: %s | R$ %.2f",
                comprador.getFileiraAssento(),
                comprador.getColunaAssento(),
                classe.getDescricao(),
                posicao,
                preco);
    }
}
