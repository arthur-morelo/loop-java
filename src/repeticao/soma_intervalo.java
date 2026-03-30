package repeticao;

import java.util.Scanner;

public class soma_intervalo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite dois valores");
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int x = 0;
		
		for (int i = n1; i <= n2; i++) {
			if (i % 2 == 1 || i % 3 == 0) {
				x = i + x;
			}
		}
		System.out.println("A soma de intervalo com condição é: " + x);
	}
}
