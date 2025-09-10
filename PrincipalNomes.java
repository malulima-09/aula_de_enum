package aula_enum;

public class PrincipalNomes {

	public static void main(String[] args) {
		for (NomesEnum nomes : NomesEnum.values()){
			System.out.println("Os nomes são: " + nomes);
		}

	}
}
