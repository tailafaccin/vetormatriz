	import java.util.Scanner;
	public class tailaemaisa {
		public static void main(String[] args) {
			Scanner entrada = new Scanner(System.in);
			String disciplina;					// declaração de variáveis
			int qtd, i, aprovados, reprovados; 	// declaração de variáveis
			float soma, media; 					// declaração de variáveis
			float[] notas = new float[4]; 		// declaração de variáveis
			soma = 0;
			aprovados = 0;
			reprovados = 0;
			System.out.println("Informe a quantidade de alunos: "); // escreva
			qtd = entrada.nextInt(); // recebe um valor do usuário
			System.out.println("Digite a disciplina: "); // escreva
			disciplina = entrada.nextLine(); // recebe uma escrita do usuário
			for (i = 0; i <= qtd; i = i + 1) { // define o for loop
				System.out.println("Digite a média do aluno " + (i + 1)+ ": "); // Digite a média do aluno [número do aluno]:
				notas[i] = entrada.nextFloat(); // recebe um valor do usuário
				soma = soma + notas[i]; // adiciona a nota para a soma
				if (notas[i] >= 6) {
					aprovados = aprovados + 1; // se a média for maior que 6, adiciona 1 para aprovados
				}
				else {
					reprovados = reprovados + 1; // se a média for menor que 6, adiciona 1 para reprovados
				}
			}
			media = soma / qtd; // média é a soma das notas divida pela quantidade de alunos
			for (i = 0; i <= qtd; i = i + 1) {
				System.out.println("Média do aluno [" + (i + 1) + "]: " + notas[i]); // escreva a média de cada aluno
				System.out.println("Disciplina: "+ disciplina); // a disciplina em qual está a média
				System.out.println("Média geral: "+ media); // a média de todos os alunos
				System.out.println("Número de aprovados: "+ aprovados); // mostra o número de alunos com nota maior que 6
				System.out.println("Número de reprovados: " + reprovados); // mostra o número de alunos com nota menor que 6
			}
		}
	}