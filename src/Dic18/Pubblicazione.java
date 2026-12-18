package Dic18;

public class Pubblicazione {
	private String nome;
	private int copieRicevute;
	private double prezzoCopertina;
	private double percentualeGuadagno;
	private int copieVendute;
	
	public Pubblicazione(String nome, int copieRicevute, double prezzoCopertina, double percentualeGuadagno, int copieVendute) {
		setNome(nome);
		setCopieRicevute(copieRicevute);
		setPrezzoCopertina(prezzoCopertina);
		setPercentualeGuadagno(percentualeGuadagno);
		setCopieVendute(copieVendute);
		
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getCopieRicevute() {
		return copieRicevute;
	}
	
	public double getPrezzoCopertina() {
		return prezzoCopertina;
	}
	
	public double getPercentualeGuadagno() {
		return percentualeGuadagno;
	}
	
	public int getCopieVendute() {
		return copieVendute;
	}
	
	public void setNome(String nome) {
		if (nome == null || nome.length() < 3) {
			System.out.println("Errore: nome troppo corto, minimo 3 caratteri");
			this.nome = "Non valido";
		} else {
			this.nome = nome;
		}
	}
	
	public void setCopieRicevute(int copieRicevute) {
		if (copieRicevute < 0) {
			System.out.println("Errore: copie ricevute non possono essere negative");
			this.copieRicevute = 0;
		} else {
			this.copieRicevute = copieRicevute;
		}
	}
	
	public void setPrezzoCopertina(double prezzoCopertina ) {
		if (prezzoCopertina <= 0) {
			System.out.println("Errore: prezzo deve essere maggiore di 0");
			this.prezzoCopertina = 0;
		} else {
			this.prezzoCopertina = prezzoCopertina;
		}
	}
	
	public void setPercentualeGuadagno(double percentualeGuadagno) {
		if (percentualeGuadagno < 5 || percentualeGuadagno > 20) {
			System.out.println("Errore: aggio deve essere tra 5% e 20%");
			this.percentualeGuadagno = 0;
		} else {
			this.percentualeGuadagno = percentualeGuadagno;
		}
	}
	
	public void setCopieVendute(int copieVendute) {
		if (copieVendute < 0) {
			System.out.println("Errore: copie vendute non possono essere negative");
			this.copieVendute = 0;
		} else if (copieVendute > copieRicevute) {
			System.out.println("Errore: copie vendute piu delle ricevute");
			this.copieVendute = this.copieRicevute;
		} else {
			this.copieVendute = copieVendute;
		}
	}
	
	public int getResi() {
		return getCopieRicevute() - getCopieVendute();
	}
	
	public double getGuadagno() {
		return getCopieVendute() * getPrezzoCopertina() * getPercentualeGuadagno() / 100.0;
	}
	
	public String toString() {
		return getNome() + "Ricevute: " + getCopieRicevute() + ", Vendute: " + getCopieVendute() + ", Resi: " + getResi() + ", Guadagno: " + getGuadagno() + " €";
	}
}
