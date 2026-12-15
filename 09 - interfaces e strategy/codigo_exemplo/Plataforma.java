package codigo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Plataforma {

    private final Map<String, Jogador> jogadores;

    public Plataforma() {
        jogadores = new HashMap<>();
    }

    public boolean cadastrarJogador(String nickname) {
        Jogador jogador = new Jogador(nickname);
        String chave = jogador.getNickname();

        if (jogadores.containsKey(chave)) {
            return false;
        }

        jogadores.put(chave, jogador);
        return true;
    }

    public Jogador buscarJogador(String nickname) {
        if (nickname == null) {
            return null;
        }

        return jogadores.get(nickname);
    }

    public List<Jogador> listarJogadores() {
        return new ArrayList<>(jogadores.values());
    }

    public void jogarPartida(String nickname) {
        buscarJogadorObrigatorio(nickname).jogarPartida();
    }

    public void perderXP(String nickname, double quantidade) {
        buscarJogadorObrigatorio(nickname).perderXP(quantidade);
    }

    private Jogador buscarJogadorObrigatorio(String nickname) {
        Jogador jogador = buscarJogador(nickname);

        if (jogador == null) {
            throw new IllegalArgumentException("Jogador não encontrado.");
        }

        return jogador;
    }
}
