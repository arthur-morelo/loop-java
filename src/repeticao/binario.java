package repeticao;

import java.util.Scanner;

public class binario {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Insira um valor para transformar em binário");
		int x = sc.nextInt();
		String binario = "";
		
		while (x > 0) {
			int resto = x % 2;
			binario = resto + binario;
			x = x / 2;
		}
		System.out.println("O valor me binário é: " + binario);
	}
}
