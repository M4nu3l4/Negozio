import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ListaSpesa {
	private boolean carta; // true se si paga con carta
	private double pay; // totale spesa
	private ArrayList<String> spesa;

	public ListaSpesa() {
		this.carta = false;
		this.pay = 0.0;
		this.spesa = new ArrayList<>();
	}

	public boolean isCarta() {
		return carta;
	}

	public void setCarta(boolean carta) {
		this.carta = carta;
	}

	public double getPay() {
		return pay;
	}

	public void setPay(double pay) {
		this.pay = pay;
	}

	public ArrayList<String> getSpesa() {
		return spesa;
	}

	public void setSpesa(ArrayList<String> spesa) {
		this.spesa = spesa;
	}

	// Metodo per cercare un prodotto nella lista tramite barcode
	public boolean cercaSpesa(String barCode) {
		for (String codice : spesa) {
			if (codice.equalsIgnoreCase(barCode)) {
				return true;
			}
		}
		return false;
	}

	// Aggiunge un prodotto alla lista tramite barcode
	public void addSpesa(String barCode) {
		if (!cercaSpesa(barCode)) {
			spesa.add(barCode);
			JOptionPane.showMessageDialog(null, "Prodotto con barcode " + barCode + " aggiunto alla spesa.");
		} else {
			JOptionPane.showMessageDialog(null, "Il prodotto è già presente nella lista della spesa.");
		}
	}

	// Stampa la lista della spesa
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Metodo di pagamento: ").append(carta ? "Carta" : "Contanti").append("\n");
		sb.append("Totale spesa: ").append(pay).append(" €\n");
		sb.append("Prodotti acquistati:\n");

		if (spesa.isEmpty()) {
			sb.append("Nessun prodotto presente.");
		} else {
			for (String codice : spesa) {
				sb.append("- Barcode: ").append(codice).append("\n");
			}
		}

		return sb.toString();
	}
}
