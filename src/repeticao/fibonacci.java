package repeticao;

import java.util.Scanner;

public class fibonacci {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Quantos termo a sequência terá: ");
		int n = sc.nextInt(); 
		int x = 0;           
		int y = 1;           
		int proximo;
		
		for (int i = 0; i < n; i++) {
		    System.out.print(x + " "); 
		    
		    proximo = x + y; 
		    x = y;           
		    y = proximo;     
		}
	}
}
