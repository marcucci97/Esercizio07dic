package esdic07;

	import java.util.ArrayList;
	import java.util.Scanner;
	
public class ListaAttori {

	public ArrayList<String> nomi = new ArrayList<>();

	//primo metodo x acquisire
	public void inserisciNomi() {
		Scanner scanner = new Scanner(System.in);
		String input = "";

		System.out.println("Inserisci i nomi, oppure digita 'stop' per terminare:");

		while (true) {
			System.out.print("> ");
			input = scanner.nextLine();


			if (input.equals("stop")) {
				break;
			}

			nomi.add(input);
		}  
		scanner.close(); //inserito perchè mi dava errore su scanner(12)
	}

	//secondo metodo per stampare
	public void stampaNomi() {
		System.out.println("Nomi inseriti:");
		for (String nome : nomi) {
			System.out.println("- " + nome);
		}
		System.exit(0);
	}
}

