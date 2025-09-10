package aula_enum;

public class PrincipalMes {

	public static void main(String[] args) {
		for (MesEnum recebeMes : MesEnum.values()) {
			System.out.println("O mês é: " + recebeMes);

		}

	}
}
