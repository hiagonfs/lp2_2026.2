package codigo;

public interface EstrategiaJogador {

    // Toda estratégia deve saber calcular o total após uma partida.
    // A implementação concreta define quanto XP será acrescentado.
    double calculaTotalXP(double totalXP);

    String getNome();
}
