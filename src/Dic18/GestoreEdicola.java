package Dic18;

import java.util.ArrayList;
import java.util.Scanner;

public class GestoreEdicola {
	private ArrayList<Pubblicazione> pubblicazioni;
	private Scanner input = new Scanner(System.in);
	
	public GestoreEdicola() {
		pubblicazioni = new ArrayList<Pubblicazione>();
	}
	
	public void aggiungi(Pubblicazione p) {
		pubblicazioni.add(p);
	}
	
	public void modifica() {
		if (pubblicazioni.size() == 0) {
			System.out.println("Lista vuota!");
			return;
		}
		
		mostraLista();
		System.out.print("Quale vuoi modificare? (numero): ");
		int pos = input.nextInt();
		input.nextLine();
		Pubblicazione p = pubblicazioni.get(pos);
		
		System.out.println("1) Nome |  2) Copie ricevute | 3) Prezzo | 4) Percentuale Guadagno | 5) Copie Vendute");
		System.out.print("Cosa modifichi? ");
		int campo = input.nextInt();
		input.nextLine();
		
		switch (campo) {
			case 1:
				System.out.println("Nuovo nome: ");
				String nuovoNome = input.nextLine();
				while (nuovoNome.length() < 3) {
					System.out.print("Nome troppo corto, minimo 3 caratteri. Riprova!");
					nuovoNome = input.nextLine();
				}
				p.setNome(nuovoNome);
				break;
			case 2:
				System.out.print("Nuove copie ricevute: ");
				int nuoveRicevute = input.nextInt();
				input.nextLine();
				while(nuoveRicevute <= 0) {
					System.out.print("Ricevute non possono essere negative. Riprova!");
					nuoveRicevute = input.nextInt();
					input.nextLine();
				}
				p.setCopieRicevute(nuoveRicevute);
				break;
			case 3:
				System.out.print("Nuovo prezzo: ");
				double nuovoPrezzo = input.nextDouble();
				input.nextLine();
				while (nuovoPrezzo <= 0) {
					System.out.print("Prezzo deve essere maggiore di 0. Riprova!");
					nuovoPrezzo = input.nextDouble();
					input.nextLine();
				}
				p.setPrezzoCopertina(nuovoPrezzo);
				break;
			case 4:
				System.out.print("Nuova percentuale (5-20): ");
				double nuovaPerc = input.nextDouble();
				input.nextLine();
				while (nuovaPerc < 5 || nuovaPerc > 20) {
					System.out.print("La percentuale deve essere tra 5 e 20. Rirpova!");
					nuovaPerc = input.nextDouble();
					input.nextLine();
				}
				p.setPercentualeGuadagno(nuovaPerc);
				break;
			case 5:
				System.out.print("Nuove copie vendute: ");
				int nuoveVendute = input.nextInt();
				input.nextLine();
				while (nuoveVendute > p.getCopieRicevute()) {
					System.out.print("Vendute piu delle ricevute. Riprova!");
					nuoveVendute = input.nextInt();
					input.nextLine();
				}
				p.setCopieVendute(nuoveVendute);
				break;
			default:
				System.out.println("Campo non valido.");
		}
		
		System.out.println("Modifica fatta!");
	}
	
	public void rimuovi() {
		if (pubblicazioni.size() == 0) {
			System.out.println("Lista vuota!");
			return;
		}
		mostraLista();
		System.out.print("Quale rimuovi? (numero)");
		int pos = input.nextInt();
		input.nextLine();
		pubblicazioni.remove(pos);
		System.out.println("Rimossa!");
	}
	
	public void riepilogoGiornaliero() {
		
		double totGuadagno = 0;
		
		System.out.println();
		System.out.println("----- RIEPILOGO GIORNALIERO -----");
		for (int i = 0; i < pubblicazioni.size(); i++) {
			Pubblicazione p = pubblicazioni.get(i);
			System.out.println("Nome: " + p.getNome() + " - Ricevute: " + p.getCopieRicevute() + ", Vendute: " + p.getCopieVendute() + ", Rese: " + p.getResi() + ", Prezzo: " + p.getPrezzoCopertina() + " €");
			
			totGuadagno += p.getGuadagno();
		}
		
		System.out.println("---- TOTALI ----");
		System.out.println("Guadagno netto complessivo: " +(Math.round(100*totGuadagno))/100.0+ " €");
	}
	
	private void mostraLista() {
		for (int i = 0; i < pubblicazioni.size(); i++) {
			System.out.println(i + " - " + pubblicazioni.get(i).getNome());
		}
	}
}
