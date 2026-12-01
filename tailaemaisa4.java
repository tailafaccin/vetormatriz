import java.util.Scanner;
public class tailaemaisa4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0, i = 0, j = 0; // declaração
		float[][] vendas;
		float[] totais;
		float totalFuncionario, totalEmpresa = 0; // ↑ declaração
		System.out.println("Informe a quantidade de funcionarios: "); //escreva
		funcionarios = entrada.nextInt(); // leia
		vendas = new float[funcionarios][]; // define limite como a quantidade de funcionários
		totais = new float[funcionarios]; // ↑
		for (int fila = 0; fila < funcionarios; fila = fila + 1) { // repete para cada funcionário
			System.out.println("Informe a quantidade de vendas do funcionario "+ fila+ ": "); // escreva
			quantidadeVendas = entrada.nextInt(); // leia a quantidade de vendas do funcionário especificado
			vendas[fila] = new float[quantidadeVendas]; // coloca as vendas na matriz
			totalFuncionario = 0;  // reseta o total do funcionário
			for (int coluna = 0; coluna < quantidadeVendas; coluna = coluna + 1) { // repita para cada venda
				System.out.println("Informe o valor da venda ["+ fila+ "]["+ coluna+ "]: R$ "); //escreva
				vendas[i][j] = entrada.nextFloat(); // define o valor da venda especificada
				totalFuncionario = totalFuncionario + vendas[fila][coluna]; // adiciona o valor da venda para o total do funcionário
			}
			totais[fila] = totalFuncionario;
			totalEmpresa = totalEmpresa + totalFuncionario; // adiciona o total do funcionário para o total da empresa
			if (totais[fila] >= 1000) {
				acimaMeta = acimaMeta + 1; // se o total do funcionário for acima de 1000, adiciona 1 para a quantidade de funcionários acima da meta
			}
			else {
				abaixoMeta = abaixoMeta + 1; // se o total for abaixo de 1000, adiciona 1 para abaixo da meta
			}
		}
		System.out.println("=== Vendas cadastradas ==="); // escreva
		for (int fila = 0; fila < funcionarios; fila = fila + 1) { // para cada funcionário faça:
			System.out.println("Funcionario "+ fila); // escreva o número do funcionário
			System.out.println("Vendas realizadas:"); // quantidade de vendas realizadas pelo funcionário
			for (int coluna = 0; coluna < fila; coluna = coluna + 1) { // para cada venda repita
				System.out.println("Venda ["+ fila+ "]["+ coluna+ "]: R$ " + vendas[fila][coluna]); // escreve o valor de cada venda
			}
			System.out.println("Total vendido pelo funcionario: R$ " + totais[fila]); // escreve o total vendido pelo funcionário
		}
		System.out.println("=== Resultado da empresa ==="); // 
		System.out.println("Total vendido pela empresa: R$ " + totalEmpresa); // escreve o total vendido pela empresa
		System.out.println("Funcionarios com vendas >= R$ 1.000,00: " + acimaMeta); // etc
		System.out.println("Funcionarios com vendas < R$ 1.000,00: " + abaixoMeta); // etc

	} 
}