package codigo2;

import codigo.Funcionario;

public class Gerente extends Funcionario {

	private double bonus;

	public Gerente(String nome, double salarioBase, String cpf, double bonus) {
		super(nome, salarioBase, cpf);
		this.bonus = bonus;
	}

	public double getBonus() {
		return bonus;
	}

	@Override
	public double calculaSalario() {
		System.out.println("Vim de Gerente");
		return salarioBase + bonus;
	}
}
