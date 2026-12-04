package logic;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import swing.CellButton;

/**
 * Stellt Funktionen zur Identifizierung und Markierung zusammenhängender Inseln
 * einer Terrain-Matrix bereit.
 */
public abstract class TerrainFunctions {

	/**
	 * Identifiziert und markiert(!) zusammenhängende Inseln. <br>
	 * Alle Zellen einer Insel erhalten als Markierung die Nummer der Insel.
	 *
	 * @param cells Liste aller Landzellen
	 * @return Gesamtzahl der identifizierten Inseln
	 */
	public static int markNeighbors(List<Cell> cells) {

		cells.forEach(Cell::deMark);

		int islandNumber = 0;

		for (Cell cell : cells) {
			if (cell.isNotMarked()) {
				inheritNeighborMarker(cells, cell, ++islandNumber);
			}
		}

		return islandNumber;
	}

	/**
	 * Überträgt die als Land gekennzeichneten grafischen Terrain-Zellen in eine
	 * Liste von Cell-Objekten.
	 */
	public static BiConsumer<List<CellButton>, List<Cell>> extractSolidCells = (buttons, cells) -> {

		for (CellButton b : buttons) {
			if (b.solid) {
				cells.add(new Cell(b.i, b.j));
			}
		}
	};

	/**
	 * Markiert alle direkt oder indirekt miteinander verbundenen Zellen einer Insel
	 * mittels Breitensuche.
	 *
	 * @param cells  Liste aller Landzellen
	 * @param start  Ausgangszelle der Insel
	 * @param island nummer der aktuel gefundenen Insel
	 */
	private static void inheritNeighborMarker(List<Cell> cells, Cell start, int island) {

		List<Cell> neighbors = new ArrayList<>();

		Consumer<Cell> markAndAdd = c -> {
			c.markWith(island);
			neighbors.add(c);
		};

		markAndAdd.accept(start);

		while (!neighbors.isEmpty()) {

			Cell current = neighbors.remove(0);

			cells.stream().filter(current.isValidNeighbor).forEach(markAndAdd);
		}
	}
}