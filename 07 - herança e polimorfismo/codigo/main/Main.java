package main;

import codigo.Funcionario;
import codigo2.Gerente;

public class Main {

	public static void main(String[] args) {

		Funcionario meuGerente = new Gerente("hiago", 10000, "3123213", 1000);

		Gerente gerenteConvertido = (Gerente) meuGerente;

	}

}
