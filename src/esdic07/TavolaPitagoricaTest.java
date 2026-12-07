package esdic07;

public class TavolaPitagoricaTest {

	public static void main(String[] args) {
		
		for (int riga = 1; riga <= 10; riga++) {
            
			for (int colonna = 1; colonna <= 10; colonna++) {
				
			int prodotto = riga * colonna;
                
			
				if (prodotto < 10) {
					System.out.print("   "); //3 sp. + 1 cifr. = 4 caratt.
				} else if (prodotto < 100) {
					System.out.print("  ");
				} else {
					System.out.print(" ");
				}
                
			System.out.print(prodotto);
			}
            
		System.out.println();
		}
	}
}


