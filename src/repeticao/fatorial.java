package repeticao;

import java.util.Scanner;

public class fatorial {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite um número para descobrir seu fatorial");
		int x = sc.nextInt();
		int F = 1;
		
		for (int i = 1; i <= x; i++) {
			F = F * i;
		}
		System.out.println("O valor do fatorial de " + x + " é " + F);
	}
}
