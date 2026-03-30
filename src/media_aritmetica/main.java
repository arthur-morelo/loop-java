package media_aritmetica;

import java.util.Scanner; 

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
        double soma = 0;      
        int contador = 0;     
        int numero;           

        System.out.println("--- Cálculo de Média (Digite 0 para sair) ---");

        do {
            System.out.print("Digite um número inteiro: ");
            numero = sc.nextInt(); 

            if (numero != 0) {
                soma = soma + numero;  
                contador++;            
            }

        } while (numero != 0); 

        
        if (contador > 0) {
            double media = soma / contador;
            System.out.println("A soma total foi: " + soma);
            System.out.println("A quantidade de números foi: " + contador);
            System.out.println("A média aritmética é: " + media);
        } else {
            System.out.println("Você encerrou o programa sem digitar números válidos.");
        }

        sc.close(); 
    }
}