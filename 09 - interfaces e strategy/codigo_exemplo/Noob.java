package codigo;

public class Noob implements EstrategiaJogador {

    @Override
    public double calculaTotalXP(double totalXP) {
        return totalXP + 5;
    }

    @Override
    public String getNome() {
        return "Noob";
    }
}
