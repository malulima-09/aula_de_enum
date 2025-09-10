package aula_enum;

public class PrincipalProdutos {

	public static void main(String[] args) {
		for (ProdutosEnum produtos : ProdutosEnum.values()) {
			System.out.println("Os produtos são: " + produtos);
		}

	}
}
