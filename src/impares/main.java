package impares;

public class main {
	public static void main(String[] args) {
		int x = 1;
		System.out.println(x);
		for (int i = 1; i < 19; i++) {
			x++;
			if (x % 2 == 1) {
				System.out.println(x);
			}
			
		}
	}
}
