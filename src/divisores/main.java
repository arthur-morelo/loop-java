package divisores;

import java.util.Iterator;
import java.util.Scanner;

public class main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite um número: ");
		int x = sc.nextInt();
		
		for (int i = 1; i < 30; i++) {
			if (x % i == 0) {
				System.out.println(i);
			}
		}
	}
}
