package repeticao;

import java.util.Scanner;

public class potencia {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um número");
		int x = sc.nextInt();
		
		System.out.println("Digite qual vai ser a sua potência");
		int y = sc.nextInt();
		int p = 1;
		
		for (int i = 1; i <= y; i++) {
			p = x * p;
		}
		System.out.println(p);
	}
}
