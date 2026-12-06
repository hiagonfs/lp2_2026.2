package codigo;

import java.util.ArrayList;

public class Supermercado {

	private ArrayList<Produto> produtos;

	public Supermercado() {
		this.produtos = new ArrayList<Produto>();
	}

	public boolean adicionarProduto(String nome, String codigo, int qtd) {
		try {
			Produto novoProduto = new Produto(nome, codigo, qtd);
			produtos.add(novoProduto);
			return true;
		} catch (NomeInvalidoException exceptionLancada) {
			System.out.println(exceptionLancada.getMessage());
			return false;
		}

	}

	public Produto pesquisaProdutoCodigo(String codigo) {

		for (Produto p : produtos) {
			if (p.getCodigoBarras().equals(codigo)) {
				return p;
			}
		}
		return null;
	}

}
