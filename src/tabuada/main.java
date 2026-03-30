package tabuada;

import java.util.Iterator;
import java.util.Scanner;

public class main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Valor para descobrir a tabuada: ");
		int x = sc.nextInt();
		
		
		for (int i = 1; i <= 10; i++) {
			int resultados = x * i;
			System.out.println(resultados);
			
		}
	}
}
