public class Scontrino {
	private double pric; // Prezzo totale originale
	private double lowpric; // Prezzo totale scontato
	private String brCode; // Codice a barre del prodotto o transazione

	public Scontrino() {
		this.pric = 0.0;
		this.lowpric = 0.0;
		this.brCode = "";
	}

	public Scontrino(double pric, double lowpric, String brCode) {
		this.pric = pric;
		this.lowpric = lowpric;
		this.brCode = brCode;
	}

	public double getPric() {
		return pric;
	}

	public void setPric(double pric) {
		this.pric = pric;
	}

	public double getLowpric() {
		return lowpric;
	}

	public void setLowpric(double lowpric) {
		this.lowpric = lowpric;
	}

	public String getBrCode() {
		return brCode;
	}

	public void setBrCode(String brCode) {
		this.brCode = brCode;
	}
}
