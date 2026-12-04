package extntional;

public class ZeroFinder {
	
	public static void main(String[] args) {
		
		findZero(-10., 10.0, 0.2);
	}

	/**
	 * Hier f(x) = x^2 - 2
	 * @param x
	 * @return
	 */
	public static double f(double x) {
		return x * x - 2;
	}

	/**
	 * Die Methode findZero() bestimmt näherungsweise mittels binärer Suche eine
	 * Nullstelle einer stetigen Funktion innerhalb eines vorgegebenen Intervalls.
	 * 
	 * Nullstelle ist der Wert des Aurgumentes x, für den gilt: f(x) == 0
	 * 
	 * Algorithmus:
	 * 
	 * 1. Berechne den Mittelpunkt m des Intervalls.
	 * 
	 * 2. Ist f(m) == 0, wurde die Nullstelle gefunden.
	 * 
	 * 3. Haben f(a) und f(m) unterschiedliche Vorzeichen, setze b = m.
	 * 
	 * 4. Andernfalls setze a = m.
	 * 
	 * 5. Wiederhole den Vorgang, solange die Intervallbreite größer als epsilon
	 * ist.
	 * 
	 * 6. Gib den Mittelpunkt des verbleibenden Intervalls zurück. Voraussetzungen:
	 * Die Funktion muss stetig sein, a < b und epsilon > 0 müssen gelten. Die
	 * Intervallgrenzen müssen unterschiedliche Funktionsvorzeichen besitzen, sofern
	 * nicht bereits eine der Grenzen eine Nullstelle ist.
	 * 
	 * AUFGABE
	 * Die Implementierung enthält jedoch einen logischen Fehler.
	 * 
	 * 1. Identifizieren Sie den Fehler.
	 * 
	 * 2. Erklären Sie, warum der Algorithmus ein falsches Ergebnis liefert.
	 * 
	 * 3. Korrigieren Sie den Quellcode.
	 * 
	 * 4. Überprüfen Sie die korrigierte Implementierung anhand des folgenden
	 * Methodenaufrufs: System.out.println(findZero(0, 2, 0.000001));
	 * 
	 * Erwartetes Ergebnis: ungefähr 1.414214.
	 * 
	 * @param a kleinerer Wert auf der X-Achse
	 * @param b größerer Wert auf der X-Achse 
	 * @param epsilon Wert für die Genauigkeit der Berechnung
	 * @return die Mitte des Abschnitts [a, b]
	 */

	public static double findZero(double a, double b, double epsilon) {

		if (f(a) == 0)
			return a;
		if (f(b) == 0)
			return b;

		if (f(a) * f(b) > 0) {
			throw new IllegalArgumentException("Kein Vorzeichenwechsel im Intervall!");
		}

		int count = 0;
		while (b - a > epsilon) {
			count ++;

			double m = (a + b) / 2;

			if (f(m) == 0) {
				return m;
			}

			if (f(a) * f(m) < 0) {
				a = m;
			} else {
				b = m;
			}
		}
		IO.print(count);

		return (a + b) / 2;
	}

}
