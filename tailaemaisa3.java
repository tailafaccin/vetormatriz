import java.util.Scanner;
public class tailaemaisa3 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int quantidadeAlunos, quantidadeDisciplinas, aprovados = 0, reprovados = 0, aluno; // declaração de variáveis
		int disciplina;
		float mediaGeral, somaNotas = 0, somaMedias = 0;
		String[] nomes;
		float[][] notas;
		float[] medias; // ↑↑↑ declaração de variáveis
		System.out.println("Quantidade de alunos: "); // escreva
		quantidadeAlunos = entrada.nextInt(); // define quantidadeAlunos como um valor que o usuário digitar
		System.out.println("Quantidade de disciplinas: "); // escreva
		quantidadeDisciplinas = entrada.nextInt(); // leia
		nomes = new String[quantidadeAlunos]; // declara limite de nomes como a quantidade de alunos
		notas = new float[quantidadeAlunos][quantidadeDisciplinas]; // ↑
		medias = new float[quantidadeAlunos]; // ↑
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) {
			System.out.println("Nome do aluno "+ (aluno + 1)+ ": "); // Nome do aluno nº:
			nomes[aluno] = entrada.nextLine(); // leia
			for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1)
			{
				System.out.println("Nota da disciplina "+ (disciplina + 1)+" para "+ nomes[aluno]+ ": "); // pede a nota de um aluno em uma disciplina especifica
 				notas[aluno][disciplina] = entrada.nextFloat(); // leia a nota 
				somaNotas = somaNotas + notas[aluno][disciplina]; // adiciona a nota para a soma de notas
			}
			medias[aluno] = somaNotas / quantidadeDisciplinas; // a média de cada aluno é a soma das notas dividida pela quantidade de disciplinas
			somaMedias = somaMedias + medias[aluno]; // adiciona a média do aluno para a soma das médias
			if (medias[aluno] >= 6.0) {
				aprovados = aprovados + 1; // se a média for maior que 6, adiciona 1 para aprovados
			}
			else {
				reprovados = reprovados + 1; // se média menor que 6, adiciona 1 para reprovas
			}
		}
		mediaGeral = somaMedias / quantidadeAlunos; // media geral é a soma das medias dos alunos dividida pela quantidade de alunos
		System.out.println("\n===== RELATORIO DA TURMA ====="); // escreva
		for (aluno = 0; aluno < quantidadeAlunos; aluno = aluno + 1) { // repete para todos os alunos
			System.out.println("Aluno: "+ nomes[aluno]); // escreve os nomes de cada aluno
			for (disciplina = 0; disciplina < quantidadeDisciplinas; disciplina = disciplina + 1)
			{
				System.out.println("Disciplina"+ (disciplina + 1)+ notas[aluno][disciplina]); // para cada aluno, notas de cada disciplina
			}
			System.out.println("Media individual: "+ medias[aluno]); // escreve média do aluno
		}
		System.out.println("Media geral da turma: "+ mediaGeral); // escreve média da turma
		System.out.println("Alunos com media igual ou superior a 6,0: "+ aprovados); //etc
		System.out.println("Alunos com media inferior a 6,0: "+ reprovados); //etc
	} 
}