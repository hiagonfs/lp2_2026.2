package codigo;

public class Produto {

	private String nome;
	private String codigoBarras;
	private int qtdEstoque;

	public Produto(String nome, String codigoBarras, int qtdEstoque) throws NomeInvalidoException {
		validaNome(nome);
		this.nome = nome;
		this.codigoBarras = codigoBarras;
		this.qtdEstoque = qtdEstoque;
	}

	public String getNome() {
		return nome;
	}

	private void validaNome(String nome) throws NomeInvalidoException {
		if (nome == null || nome.isEmpty()) {
			throw new NomeInvalidoException("Nome está nulo ou vazio");
		}
	}

	public void setNome(String nome) throws NomeInvalidoException {
		validaNome(nome);
		this.nome = nome;
	}

	public String getCodigoBarras() {
		return codigoBarras;
	}

	public void setCodigoBarras(String codigoBarras) {
		this.codigoBarras = codigoBarras;
	}

	public int getQtdEstoque() {
		return qtdEstoque;
	}

	public void setQtdEstoque(int qtdEstoque) {
		this.qtdEstoque = qtdEstoque;
	}

}
