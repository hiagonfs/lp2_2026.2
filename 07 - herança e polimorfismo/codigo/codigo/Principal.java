package codigo;

import java.util.ArrayList;

import codigo2.Gerente;

public class Principal {

	public static void main(String[] args) {

		ArrayList<Funcionario> funcionarios = new ArrayList<>();

		Funcionario func = new Gerente("hiago", 10000, "3123213", 1000);

		Gerente meuGerente2 = new Gerente("hiago", 10000, "3123213", 1000);

		Vendedor meuVendedor = new Vendedor("hiago", 10000, "3123213", 1000, 100);

		funcionarios.add(func);

		funcionarios.add(meuGerente2);

		funcionarios.add(meuVendedor);

		for (Funcionario f : funcionarios) {
			System.out.println(f.calculaSalario());
		}

	}

}
