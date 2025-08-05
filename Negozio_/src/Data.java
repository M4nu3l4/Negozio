import java.util.Calendar;
import java.util.GregorianCalendar;

public class Data {
	private GregorianCalendar c;

	public Data() {
		c = new GregorianCalendar();
	}

	public Data(int g, int m, int a) {
		c = new GregorianCalendar(a, m - 1, g); // mese: 0-based
	}

	public int getDifference(Data d) {
		long cm = c.getTimeInMillis();
		long dm = d.c.getTimeInMillis();
		return (int) ((cm - dm) / (24 * 60 * 60 * 1000));
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Data))
			return false;
		return c.equals(((Data) obj).c);
	}

	@Override
	public String toString() {
		int anno = c.get(Calendar.YEAR);
		int mese = c.get(Calendar.MONTH) + 1;
		int giorno = c.get(Calendar.DATE);
		return giorno + "/" + mese + "/" + anno;
	}
}
