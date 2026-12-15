package codigo;

public class Jogador {

    private final String nickname;
    private double totalXP;

    // Contexto do Strategy: o jogador TEM uma estratégia.
    // Ele pode trocar seu comportamento sem trocar de classe.
    private EstrategiaJogador estrategia;

    public Jogador(String nickname) {
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new IllegalArgumentException("O nickname não pode ficar vazio.");
        }

        this.nickname = nickname.trim();
        this.totalXP = 0;
        atualizarEstrategia();
    }

    public String getNickname() {
        return nickname;
    }

    public double getTotalXP() {
        return totalXP;
    }

    public String getNomeEstrategia() {
        return estrategia.getNome();
    }

    public void jogarPartida() {
        // Ponto central do Strategy: delegamos o cálculo ao objeto atual.
        // A mesma chamada executa Noob ou Veterano por polimorfismo.
        totalXP = estrategia.calculaTotalXP(totalXP);

        // Primeiro a partida usa a estratégia que estava ativa.
        // Depois o novo total determina a estratégia da PRÓXIMA partida.
        atualizarEstrategia();
    }

    public void perderXP(double quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A perda deve ser um número maior que zero.");
        }

        // Perder mais XP do que se possui deixa o total em zero.
        totalXP = totalXP - quantidade;

        if (totalXP < 0) {
            totalXP = 0;
        }

        //a troca também precisa ocorrer quando o XP diminui.
        atualizarEstrategia();
    }

    private void atualizarEstrategia() {
        // este if seleciona a estratégia; o cálculo do ganho fica nas classes
        // Noob e Veterano. A regra vale em ambos os sentidos, após cada mudança.
        if (totalXP >= 100) {
            estrategia = new Veterano();
        } else {
            estrategia = new Noob();
        }
    }

    // Não há setTotalXP: alterar o XP pelas operações acima garante que
    // o total e a estratégia permaneçam coerentes. O nickname é fixo porque
    // identifica o jogador no cadastro da Plataforma.
}
