import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Alimentari extends Prodotto {
	private Data scadenza;
	private ArrayList<Alimentari> alimenti;

	public Alimentari() {
		super();
		this.scadenza = new Data(); // usa la tua classe Data
		this.alimenti = new ArrayList<>();
	}

	public Alimentari(String barCode, String sum, double price, Data scadenza) {
		super(barCode, sum, price);
		this.scadenza = scadenza;
	}

	public Data getScadenza() {
		return scadenza;
	}

	public void setScadenza(Data scadenza) {
		this.scadenza = scadenza;
	}

	public ArrayList<Alimentari> getAlimenti() {
		return alimenti;
	}

	public void setAlimenti(ArrayList<Alimentari> alimenti) {
		this.alimenti = alimenti;
	}

	@Override
	public void applicaSconto() {
		Data oggi = new Data();
		int giorniAllaScadenza = scadenza.getDifference(oggi); // positivo se scade dopo oggi
		if (giorniAllaScadenza <= 3) {
			price = price * 0.8; // 20% di sconto
			JOptionPane.showMessageDialog(null, "Sconto del 20% applicato. Nuovo prezzo: " + price + " €");
		} else {
			JOptionPane.showMessageDialog(null, "Il prodotto non è vicino alla scadenza. Nessuno sconto applicato.");
		}
	}

	public void addAlimento(String barCode, String sum, double price, Data scadenza) {
		Alimentari nuovo = new Alimentari(barCode, sum, price, scadenza);
		alimenti.add(nuovo);
		JOptionPane.showMessageDialog(null, "Alimento aggiunto:\n" + nuovo);
	}

	public void removeAli(String barCode) {
		boolean rimosso = false;
		for (int i = 0; i < alimenti.size(); i++) {
			if (alimenti.get(i).getBarCode().equalsIgnoreCase(barCode)) {
				alimenti.remove(i);
				rimosso = true;
				JOptionPane.showMessageDialog(null, "Prodotto con barcode " + barCode + " rimosso.");
				break;
			}
		}
		if (!rimosso) {
			JOptionPane.showMessageDialog(null, "Nessun prodotto con barcode " + barCode + " trovato.");
		}
	}

	@Override
	public void InserisciDatiProdotto() {
		super.InserisciDatiProdotto();

		try {
			int giorno = Integer.parseInt(JOptionPane.showInputDialog("Inserisci giorno di scadenza"));
			int mese = Integer.parseInt(JOptionPane.showInputDialog("Inserisci mese di scadenza"));
			int anno = Integer.parseInt(JOptionPane.showInputDialog("Inserisci anno di scadenza"));
			scadenza = new Data(giorno, mese, anno);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Data inserita non valida. Impostata la data odierna.");
			scadenza = new Data(); // oggi
		}
	}

	@Override
	public String toString() {
		return super.toString() + "\nScadenza: " + scadenza;
	}
}
