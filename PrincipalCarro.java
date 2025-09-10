package aula_enum;

public class PrincipalCarro {

	public static void main(String[] args) {
		for (CarroEnum marcaCarro : CarroEnum.values()) {
			System.out.println("A marca do Carro é: " + marcaCarro);
		}

	}

}
