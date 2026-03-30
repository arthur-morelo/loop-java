package repeticao;

import java.util.Scanner;

public class validacao_de_dados {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Coloque a sua idade");
		int idade = sc.nextInt();
		System.out.println("Coloque o seu salário");
		double salario = sc.nextDouble();
		
		while (idade < 0 || idade > 150) {
			System.out.println("Idade inválida! Coloque entre 0 e 150");
			System.out.println("Tente denovo");
			idade = sc.nextInt();
		}
		while (salario <= 0) {
			System.out.println("Salário inválido! Coloque um valor maior que 0");
			System.out.println("Tente novamente");
			salario = sc.nextDouble();
		}
	}
}
