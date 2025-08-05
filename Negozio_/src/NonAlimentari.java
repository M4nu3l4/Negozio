import java.util.ArrayList;

import javax.swing.JOptionPane;

public class NonAlimentari extends Prodotto {
	private String material;
	private ArrayList<NonAlimentari> oggetti;

	public NonAlimentari() {
		super();
		this.material = "";
		this.oggetti = new ArrayList<>();
	}

	public NonAlimentari(String barCode, String sum, double price, String material) {
		super(barCode, sum, price);
		this.material = material;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public ArrayList<NonAlimentari> getOggetti() {
		return oggetti;
	}

	public void setOggetti(ArrayList<NonAlimentari> oggetti) {
		this.oggetti = oggetti;
	}

	@Override
	public void applicaSconto() {
		price = price * 0.9; // Sconto 10%
		JOptionPane.showMessageDialog(null, "Sconto del 10% applicato. Nuovo prezzo: " + price + " €");
	}

	public void addOggetto(String barCode, String sum, double price, String material) {
		NonAlimentari nuovo = new NonAlimentari(barCode, sum, price, material);
		oggetti.add(nuovo);
		JOptionPane.showMessageDialog(null, "Oggetto non alimentare aggiunto:\n" + nuovo);
	}

	public void removeOgg(String barCode) {
		boolean rimosso = false;
		for (int i = 0; i < oggetti.size(); i++) {
			if (oggetti.get(i).getBarCode().equalsIgnoreCase(barCode)) {
				oggetti.remove(i);
				rimosso = true;
				JOptionPane.showMessageDialog(null, "Oggetto con barcode " + barCode + " rimosso.");
				break;
			}
		}
		if (!rimosso) {
			JOptionPane.showMessageDialog(null, "Nessun oggetto con barcode " + barCode + " trovato.");
		}
	}

	@Override
	public void InserisciDatiProdotto() {
		super.InserisciDatiProdotto();
		material = JOptionPane.showInputDialog("Inserisci il materiale del prodotto");
	}

	@Override
	public String toString() {
		return super.toString() + "\nMateriale: " + material;
	}
}
