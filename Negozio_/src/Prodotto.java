import javax.swing.JOptionPane;

public class Prodotto {
	protected String barCode;
	protected String sum;
	protected double price;

	public Prodotto() {
		barCode = "";
		sum = "";
		price = 0.0;
	}

	public Prodotto(String barCode, String sum, double price) {
		this.barCode = barCode;
		this.sum = sum;
		this.price = price;
	}

	public String getBarCode() {
		return barCode;
	}

	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	public String getSum() {
		return sum;
	}

	public void setSum(String sum) {
		this.sum = sum;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void applicaSconto() {
		// Sconto generico: nessun cambiamento
	}

	public void InserisciDatiProdotto() {
		barCode = JOptionPane.showInputDialog("Inserisci il BarCode");
		sum = JOptionPane.showInputDialog("Inserisci la descrizione del prodotto");

		String prezzoStr = JOptionPane.showInputDialog("Inserisci il prezzo");
		while (true) {
			try {
				price = Double.parseDouble(prezzoStr);
				if (price <= 0)
					throw new Exception();
				break;
			} catch (Exception e) {
				prezzoStr = JOptionPane.showInputDialog("Valore errato. Inserisci un prezzo valido (> 0):");
			}
		}
	}

	@Override
	public String toString() {
		return "Codice a barre: " + barCode + "\nDescrizione: " + sum + "\nPrezzo: " + price + " €";
	}
}