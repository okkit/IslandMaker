/**
 * @author ValentinaTikko
 */
package logic;

import java.util.function.Predicate;

/**
 * Repräsentiert eine Zelle innerhalb einer zweidimensionalen Matrix. Eine Zelle
 * wird durch ihre Zeilen- und Spaltenindizes eindeutig innerhalb der Matrix
 * positioniert.
 *
 * <p>
 * Die Klasse stellt Prädikate zur Überprüfung der räumlichen Beziehung zwischen
 * zwei Zellen bereit. Dabei werden sowohl orthogonal als auch diagonal
 * benachbarte Zellen berücksichtigt.
 * </p>
 *
 * <p>
 * Darüber hinaus kann eine Zelle mit einem ganzzahligen Wert markiert werden.
 * Ein negativer Markierungswert kennzeichnet eine nicht markierte Zelle.
 * </p>
 */
public class Cell {

	public int i; // Zeilenindex innerhalb der 2d-Matrix.
	public int j; // Spaltenindex innerhalb der 2d-Matrix.

	/// Markierungswert der Zelle. Ein negativer Wert kennzeichnet eine nicht
	/// markierte Zelle. Der Initialwert ist -1.
	private int marker = -1;

	/**
	 * In den folgenden Funktionen wird geprüft, ob sich die als Parameter
	 * übergebene Zelle unmittelbar westlich, östlich, nördlich etc. dieser Zelle
	 * (der Instanz this) befindet.
	 */
//	boolean west (Cell c){return j == c.j && i - 1 == c.i}
	Predicate<Cell> west = c -> j == c.j && i - 1 == c.i;
	Predicate<Cell> east = c -> j == c.j && i + 1 == c.i;
	Predicate<Cell> north = c -> i == c.i && j - 1 == c.j;
	Predicate<Cell> south = c -> i == c.i && j + 1 == c.j;
	Predicate<Cell> north_west = c -> i - 1 == c.i && j - 1 == c.j;
	Predicate<Cell> north_east = c -> i + 1 == c.i && j - 1 == c.j;
	Predicate<Cell> south_west = c -> i - 1 == c.i && j + 1 == c.j;
	Predicate<Cell> south_east = c -> i + 1 == c.i && j + 1 == c.j;

	/// Prüft, ob die übergebene Zelle unmittelbar benachbart ist. Das Prädikat
	/// entsteht durch die logische ODER-Verknüpfung der acht richtungsabhängigen
	/// Nachbarschaftsprädikate. Es beschreibt somit eine Achtfachnachbarschaft
	/// (Moore-Nachbarschaft). Eine Zelle ist nicht zu sich selbst benachbart.

	Predicate<Cell> isNeighbor = west.or(east).or(north).or(south).or(north_west).or(north_east).or(south_west)
			.or(south_east);

	/// Prüft, ob die übergebene Zelle nicht markiert ist. Das Prädikat liefert
	/// {@code true}, wenn der Markierungswert der übergebenen Zelle negativ ist.
	public static Predicate<Cell> notMarked = c -> c.marker < 0;

	/// Prüft, ob die übergebene Zelle ein gültiger Nachbar ist. Eine Zelle gilt als
	/// gültiger Nachbar, wenn sie unmittelbar benachbart und noch nicht markiert
	/// ist.
	/// </p>
	/// Das Prädikat entsteht durch die logische UND-Verknüpfung der Predicate
	/// notMarked und isNeighbor.
	Predicate<Cell> isValidNeighbor = notMarked.and(isNeighbor);

	/**
	 * Erzeugt eine nicht markierte Zelle mit den angegebenen Positionsindizes.
	 *
	 * @param row Zeilenindex der Zelle
	 * @param col Spaltenindex der Zelle
	 */
	public Cell(int row, int col) {
		i = row;
		j = col;
	}

	/**
	 * Weist der Zelle den angegebenen Markierungswert zu. Ein bereits vorhandener
	 * Markierungswert wird überschrieben.
	 *
	 * @param marker Markierungswert; ein nicht negativer Wert kennzeichnet eine
	 *               markierte Zelle, ein negativer Wert eine nicht markierte Zelle
	 */
	public void markWith(int marker) {
		this.marker = marker;
	}

	/**
	 * Entfernt die Markierung der Zelle, indem der Markierungswert auf -1
	 * zurückgesetzt wird.
	 */
	public void deMark() {
		marker = -1;
	}

	/**
	 * Prüft, ob die Zelle markiert ist.
	 *
	 * @return true, wenn die Zelle markiert ist, sonst false
	 */
	public boolean isMarked() {
		return !isNotMarked();
	}

	/**
	 * Prüft, ob die Zelle nicht markiert ist.
	 *
	 * @return true, wenn der Markierungswert negativ ist, sons false
	 */
	public boolean isNotMarked() {
		return marker < 0;
	}

	/**
	 * Liefert den aktuellen Markierungswert der Zelle.
	 *
	 * @return aktueller Markierungswert der Zelle; ein negativer Wert kennzeichnet
	 *         eine nicht markierte Zelle
	 */
	public int getMarker() {
		return marker;
	}

}
