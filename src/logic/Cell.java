package logic;

import java.util.function.Predicate;

public class Cell{

	public int i;
	public int j;
	private int marker = -1;

	Predicate<Cell> west = c -> j == c.j && i - 1 == c.i;
	Predicate<Cell> east = c -> j == c.j && i + 1 == c.i;
	Predicate<Cell> north = c -> i == c.i && j - 1 == c.j;
	Predicate<Cell> south = c -> i == c.i && j + 1 == c.j;
	Predicate<Cell> north_west = c -> i - 1 == c.i && j - 1 == c.j;
	Predicate<Cell> north_east = c -> i + 1 == c.i && j - 1 == c.j;
	Predicate<Cell> south_west = c -> i - 1 == c.i && j + 1 == c.j;
	Predicate<Cell> south_east = c -> i + 1 == c.i && j + 1 == c.j;

	Predicate<Cell> isNeighbor = west.or(east).or(north).or(south).or(north_west).or(north_east).or(south_west)
			.or(south_east);
	
	public static Predicate<Cell> notMarked = c -> c.marker < 0;

	Predicate<Cell> isValidNeighbor = notMarked.and(isNeighbor);

	public Cell(int row, int col) {
		i = row;
		j = col;
	}
	
	public void markWith(int marker) {
		this.marker = marker;
	}
	
	public void deMark() {
		marker = -1;
	}
	
	public boolean isMarked() {
		return !isNotMarked();
	}
	
	public boolean isNotMarked() {
		return marker < 0;
	}

	public int getMarker() {
		return marker;
	}
	
	
}
