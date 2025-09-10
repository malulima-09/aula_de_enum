package aula_enum;

public class PrincipalDisciplinas {

	public static void main(String[] args) {
		for (DisciplinasEnum disciplina : DisciplinasEnum.values()) {
			System.out.println("As disciplinas são: " + disciplina);

		}

	}
}
