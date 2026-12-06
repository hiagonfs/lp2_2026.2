package codigo;

public class Vendedor extends Funcionario {

	private double comissao;
	private double totalDeVendas;

	public Vendedor(String nome, double salarioBase, String cpf, double comissao, double totalDeVendas) {
		super(nome, salarioBase, cpf);
		this.comissao = comissao;
		this.totalDeVendas = totalDeVendas;
	}

	@Override
	public double calculaSalario() {
		System.out.println("Vim de Vendedor");
		return salarioBase + totalDeVendas + comissao;
	}

}
