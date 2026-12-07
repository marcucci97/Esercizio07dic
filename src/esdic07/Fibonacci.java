package esdic07;

public class Fibonacci {

	public void mostraSequenza() {
	
		int a = 0;
		int b = 1;
		int c;
		
		while (a < 100) {
			System.out.print(a + " ");
			
			c = a + b;
			a = b;
			b = c;
			
		}
		System.out.println();	
	}
}
