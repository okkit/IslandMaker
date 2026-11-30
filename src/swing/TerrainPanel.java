package swing;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import logic.Cell;
import logic.TerrainFunctions;

/**
 * Repräsentiert die grafische Oberfläche zur Erstellung und Identifizierung
 * zusammenhängender Inseln innerhalb einer zweidimensionalen Terrain-Matrix.
 *
 * <p>
 * Die einzelnen Terrain-Zellen werden durch {@link CellButton}-Objekte
 * repräsentiert und mithilfe eines {@link GridLayout} angeordnet.
 * </p>
 *
 * <p>
 * Die fachliche Verarbeitung der Terrain-Daten erfolgt durch die Klasse
 * {@link TerrainFunctions}.
 * </p>
 *
 * @see CellButton
 * @see TerrainFunctions
 */
public class TerrainPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Vorgesehene Größe einer Terrain-Zelle in Pixeln.
	 */
	private static final int DIM = 50;

	/**
	 * Initiale Anzahl der Terrain-Zeilen.
	 */
	private static final int DEFAULT_ROWS = 10;

	/**
	 * Initiale Anzahl der Terrain-Spalten.
	 */
	private static final int DEFAULT_COLS = 10;

	/**
	 * Liste aller grafischen Zellen des Terrains.
	 */
	private final List<CellButton> buttons = new ArrayList<>();

	/**
	 * Erzeugt ein TerrainPanel mit den standardmäßig vorgesehenen Dimensionen.
	 */
	public TerrainPanel() {
		createTerrain(DEFAULT_ROWS, DEFAULT_COLS);
	}

	/**
	 * Erstellt eine neue Terrain-Matrix mit den angegebenen Dimensionen sowie den
	 * zugehörigen Steuerelementen.
	 *
	 * <p>
	 * Ein bereits vorhandenes Terrain wird vollständig entfernt. Anschließend
	 * werden das Layout und die grafischen Komponenten neu aufgebaut.
	 * </p>
	 *
	 * @param rows Anzahl der Terrain-Zeilen
	 * @param cols Anzahl der Terrain-Spalten
	 * @throws IllegalArgumentException wenn eine Dimension kleiner als eins ist
	 */
	public void createTerrain(int rows, int cols) {

		if (rows < 1 || cols < 1) {
			throw new IllegalArgumentException("Terrain dimensions must be positive.");
		}

		clearTerrain();

		setLayout(new GridLayout(0, cols));

		createCellButtons(rows, cols);
		createControlButtons();

		setPreferredSize(new java.awt.Dimension(cols * DIM, (rows + (cols == 1 ? 2 : 1)) * DIM));

		revalidate();
		repaint();
	}

	/**
	 * Erzeugt die grafischen Zellen des Terrains.
	 *
	 * <p>
	 * Jede Zelle erhält ihre Positionsindizes und wird sowohl dem Panel als auch
	 * der Liste der Terrain-Zellen hinzugefügt.
	 * </p>
	 *
	 * @param rows Anzahl der Zeilen
	 * @param cols Anzahl der Spalten
	 */
	private void createCellButtons(int rows, int cols) {

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {

				CellButton button = new CellButton(i, j);

				buttons.add(button);
				add(button);
			}
		}
	}

	/**
	 * Erstellt die Steuerelemente zur Identifizierung von Inseln und zum
	 * Zurücksetzen des Terrains.
	 */
	private void createControlButtons() {
		createCalculateButton();
		createResetButton();
	}

	/**
	 * Erstellt die Schaltfläche zur Identifizierung zusammenhängender Inseln.
	 *
	 * @see #identifyIslands()
	 */
	private void createCalculateButton() {

		JButton button = new JButton();

		button.setIcon(new ImageIcon("calculate.png"));
		button.setToolTipText("Inseln identifizieren");
		button.addActionListener(_ -> identifyIslands());

		add(button);
	}

	/**
	 * Erstellt die Schaltfläche zum Zurücksetzen des Terrains.
	 *
	 * @see #resetTerrain()
	 */
	private void createResetButton() {

		JButton button = new JButton();

		button.setIcon(new ImageIcon("reset.png"));
		button.setToolTipText("Terrain zurücksetzen");
		button.addActionListener(_ -> resetTerrain());

		add(button);
	}

	/**
	 * Setzt sämtliche Terrain-Zellen in ihren Ausgangszustand zurück und aktiviert
	 * sie erneut.
	 *
	 * @see CellButton#reset()
	 */
	private void resetTerrain() {

		buttons.forEach(CellButton::reset);

		buttons.forEach(button -> button.setEnabled(true));
	}

	/**
	 * Identifiziert zusammenhängende Inseln innerhalb des aktuellen Terrains.
	 *
	 * <p>
	 * Die Verarbeitung umfasst folgende Schritte:
	 * </p>
	 *
	 * <ol>
	 * <li>Deaktivieren der Terrain-Zellen.</li>
	 * <li>Extrahieren der Landzellen.</li>
	 * <li>Identifizieren zusammenhängender Inseln.</li>
	 * <li>Übertragen der Inselmarkierungen auf die grafischen Terrain-Zellen.</li>
	 * </ol>
	 *
	 * @see TerrainFunctions#extractSolidCells
	 * @see TerrainFunctions#markNeighbors(List)
	 * @see #displayIslands(List)
	 */
	private void identifyIslands() {

		buttons.forEach(button -> button.setEnabled(false));

		List<Cell> cells = new ArrayList<>();

		TerrainFunctions.extractSolidCells.accept(buttons, cells);

		TerrainFunctions.markNeighbors(cells);

		displayIslands(cells);
	}

	/**
	 * Überträgt die Markierungswerte der identifizierten Inseln auf die
	 * entsprechenden grafischen Zellen.
	 *
	 * @param cells Liste der markierten Landzellen
	 */
	private void displayIslands(List<Cell> cells) {

		for (Cell cell : cells) {

			CellButton button = getCellButtonAt(cell.i, cell.j);

			if (button != null) {
				button.setIsland(cell.getMarker());
			}
		}
	}

	/**
	 * Sucht eine grafische Terrain-Zelle anhand ihrer Positionsindizes.
	 *
	 * @param row Zeilenindex der gesuchten Zelle
	 * @param col Spaltenindex der gesuchten Zelle
	 * @return die gesuchte Terrain-Zelle oder {@code null}, wenn keine
	 *         entsprechende Zelle existiert
	 */
	private CellButton getCellButtonAt(int row, int col) {

		return buttons.stream().filter(b -> b.i == row && b.j == col).findFirst().orElse(null);
	}

	/**
	 * Entfernt sämtliche grafischen Komponenten aus dem Panel und leert die Liste
	 * der Terrain-Zellen.
	 */
	private void clearTerrain() {
		removeAll();
		buttons.clear();
	}
}