package aula_enum;

public class PrincipalMarcas {

	public static void main(String[] args) {

		for (MarcasEnum marcas : MarcasEnum.values()) {
			System.out.println("A marca é: " + marcas);
		}

	}
}
