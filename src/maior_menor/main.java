package maior_menor;

import java.util.Scanner;

public class main {
	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        int maior = Integer.MIN_VALUE; 
        int numero;
        boolean digitouAlgo = false;

        System.out.println("--- Descubra o Maior Número (Digite 0 para sair) ---");

        do {
            System.out.print("Digite um número inteiro: ");
            numero = sc.nextInt();

            if (numero != 0) {
                if (numero > maior) {
                    maior = numero; 
                }
                digitouAlgo = true;
            }

        } while (numero != 0);

        if (digitouAlgo) {
            System.out.println("O maior número digitado foi: " + maior);
        } else {
            System.out.println("Nenhum número (além do zero) foi digitado.");
        }

        sc.close();
	}
}
