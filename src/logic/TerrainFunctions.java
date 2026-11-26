package logic;

import java.util.List;
import java.util.function.BiConsumer;

import swing.CellButton;


public abstract class TerrainFunctions {

	public static void neighborsMaker(List<Cell> cells) {
		int count = 0;
		for (Cell c1 : cells) {
			if (c1.isMarked())
				continue;
			if (!marker(cells, c1)) {
				c1.markWith(++count);
			}
		}
	}
	
	public static BiConsumer<List<CellButton>, List<Cell>> marker = (buttons, cells) -> {
		for (CellButton b : buttons) {
			if (b.solid) {
				cells.add(new Cell(b.i, b.j));
			}
		}
	};
	
	private static boolean marker(List<Cell> cells, Cell c1) {
		for (Cell c2 : cells) {
			if (c2.isMarked() && c2.isNeighbor.test(c1)) {
				c1.markWith(c2.getMarker());
				return true;
			}
		}
		return false;
	}

}
