package repeticao;

import java.util.Scanner;

public class primo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int x = sc.nextInt(); 
        
        boolean ehPrimo = true;

        if (x <= 1) {
            ehPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(x); i++) {
                if (x % i == 0) {
                    ehPrimo = false; 
                    break;           
                }
            }
        }

        if (ehPrimo) {
            System.out.println("O número " + x + " é primo.");
        } else {
            System.out.println("O número " + x + " não é primo.");
        }
        
        sc.close();
    }
}
