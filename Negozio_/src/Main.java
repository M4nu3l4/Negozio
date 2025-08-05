import javax.swing.JOptionPane;

public class Main {
	public static void main(String[] args) {
		// Creiamo un oggetto Alimentari
		Alimentari prodottoAlim = new Alimentari();
		prodottoAlim.InserisciDatiProdotto(); // Inserisci da JOptionPane
		prodottoAlim.applicaSconto(); // Applica sconto se scadenza è vicina

		// Creiamo un oggetto NonAlimentare
		NonAlimentari prodottoNonAlim = new NonAlimentari();
		prodottoNonAlim.InserisciDatiProdotto(); // Inserisci da JOptionPane
		prodottoNonAlim.applicaSconto(); // Applica sconto fisso del 10%

		// Aggiungiamo prodotti a una lista della spesa
		ListaSpesa lista = new ListaSpesa();
		lista.setCarta(true); // impostiamo pagamento con carta
		lista.setPay(prodottoAlim.getPrice() + prodottoNonAlim.getPrice());
		lista.addSpesa(prodottoAlim.getBarCode());
		lista.addSpesa(prodottoNonAlim.getBarCode());

		// Visualizziamo la lista della spesa
		JOptionPane.showMessageDialog(null, lista.toString());

		// Creiamo lo scontrino finale
		Scontrino scontrino = new Scontrino();
		scontrino.setPric(prodottoAlim.getPrice() + prodottoNonAlim.getPrice());
		scontrino.setLowpric(lista.getPay());
		scontrino.setBrCode(prodottoAlim.getBarCode() + " & " + prodottoNonAlim.getBarCode());

		JOptionPane.showMessageDialog(null,
				"SCONTRINO\n" + "Prodotti: " + scontrino.getBrCode() + "\n" + "Prezzo pieno: " + scontrino.getPric()
						+ " €\n" + "Prezzo pagato: " + scontrino.getLowpric() + " €\n" + "Pagamento con carta: "
						+ (lista.isCarta() ? "Sì" : "No"));
	}
}
