package codigo;

public class Veterano implements EstrategiaJogador {

    @Override
    public double calculaTotalXP(double totalXP) {
        return totalXP + 10;
    }

    @Override
    public String getNome() {
        return "Veterano";
    }
}
