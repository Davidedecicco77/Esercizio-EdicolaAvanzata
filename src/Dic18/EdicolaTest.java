package Dic18;

import java.util.Scanner;

public class EdicolaTest {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		GestoreEdicola gestore = new GestoreEdicola();
		int scelta ;
		
		do {
			System.out.println("======== EDICOLA ========");
			System.out.println("1) Inserisci pubblicazione");
			System.out.println("2) Modifica pubblicazione");
			System.out.println("3) Rimuovi pubblicazione");
			System.out.println("4) Riepilogo giornaliero");
			System.out.println("5) Esci");
			System.out.print("Scelta: ");
			scelta = input.nextInt();
			input.nextLine();
			
			switch (scelta) {
				case 1:
					System.out.print("Nome pubblicazione: ");
					String nome = input.nextLine();
					while (nome.length() < 3) {
						System.out.print("Nome troppo corto, minimo 3 caratteri. Riprova!");
						nome = input.nextLine();
					}
					System.out.print("Copie ricevute: ");
					int ricevute = input.nextInt();
					input.nextLine();
					while (ricevute <= 0) {
						System.out.print("Ricevute non possono essere negative. Riprova!");
						ricevute =  input.nextInt();
						input.nextLine();
					}
					System.out.print("Prezzo di copertina: ");
					double prezzo = input.nextDouble();
					input.nextLine();
					while (prezzo <= 0) {
						System.out.print("Prezzo deve essere maggiore di 0. Riprova!");
						prezzo = input.nextDouble();
						input.nextLine();
					}
					System.out.print("Percentuale guadagno (5 - 20): ");
					double perc = input.nextDouble();
					input.nextLine();
					while (perc < 5 || perc > 20) {
						System.out.print("La percentuale deve essere tra 5 e 20. Rirpova!");
						perc = input.nextDouble();
						input.nextLine();
					}
					System.out.print("Copie vendute a fine giornata: ");
					int vendute = input.nextInt();
					input.nextLine();
					while (vendute > ricevute) {
						System.out.print("Vendute piu delle ricevute. Riprova!");
						vendute = input.nextInt();
						input.nextLine();
					}
					gestore.aggiungi(new Pubblicazione(nome, ricevute, prezzo, perc, vendute));
					System.out.println("Inserita!");
					break;
				case 2:
					gestore.modifica();
					break;
				case 3:
					gestore.rimuovi();
					break;
				case 4:
					gestore.riepilogoGiornaliero();
					break;
				case 5:
					System.out.println("Ciao, buona giornata!");
					break;
				default:
					System.out.println("Scelta non valida!");
			}
		} while (scelta != 5);
			
		input.close();
		System.exit(0);
	}

}
