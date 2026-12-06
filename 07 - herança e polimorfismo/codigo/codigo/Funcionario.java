package codigo;

public abstract class Funcionario {

	protected String nome;
	protected double salarioBase;
	protected String cpf;

	public Funcionario(String nome, double salarioBase, String cpf) {
		this.nome = nome;
		this.salarioBase = salarioBase;
		this.cpf = cpf; 
	}

	public String getNome() {
		return nome;
	}

	public double getSalarioBase() {
		return salarioBase;
	}

	public String getCpf() {
		return cpf;
	}
	
	public abstract double calculaSalario();

}
