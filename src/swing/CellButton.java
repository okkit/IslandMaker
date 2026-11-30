/**
 * @author okkit
 */
package swing;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JButton;

/**
 * Beschreibt eine grafische Zelle innerhalb einer zweidimensionalen
 * Terrain-Matrix.
 *
 * Ein Zellen-Button kann entweder Land oder Wasser repräsentieren. Dem
 * entsprechend haben die Zellen-Buttons unterschiedliche Hintergrundfarben.
 *
 * @see JButton
 * @see TerrainPanel
 */
public class CellButton extends JButton {

	private static final Color COLOR_LAND = new Color(139, 154, 91);
	private static final Color COLOR_WATER = new Color(0, 48, 73);

	public int i; // Zeilenindex der Zelle innerhalb der Terrain-Matrix.
	public int j; // Spaltenindex der Zelle innerhalb der Terrain-Matrix.

	/// Nummer der Insel, zu der die Zelle gehört. Der Wert -1 bedeutet eine Zelle,
	/// die noch keiner Insel zugeordnet wurde.
	public int island = -1;

	public boolean solid = false; // ist die Zelle Land oder Wasser

	/**
	 * Erzeugt eine grafische Terrain-Zelle mit den angegebenen Positionsindizes.
	 * Initial repräsentiert die Zelle Wasser und ist keiner Insel zugeordnet.
	 *
	 * @param row Zeilenindex der Zelle
	 * @param col Spaltenindex der Zelle
	 */
	public CellButton(int row, int col) {
		this();
		i = row;
		j = col;
	}

	/**
	 * Erzeugt eine grafische Terrain-Zelle und initialisiert deren Darstellung und
	 * Verhalten.
	 *
	 * @see #wasClicked()
	 */
	public CellButton() {
		super();
		setBackground(COLOR_WATER);
		setForeground(Color.BLACK);
		setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
		setFocusPainted(false);
		addActionListener(_ -> wasClicked());
	}

	/**
	 * Verarbeitet das Klicken auf die Zelle.
	 *
	 * Der aktuelle Terrain-Zustand wird invertiert und die Hintergrundfarbe
	 * entsprechend angepasst:<br>
	 * Eine Landzelle wird nach dem Klick zu einer Wasserzelle und eine Wasserzelle
	 * zu einer Landzelle.
	 *
	 * @see #setSolid(boolean)
	 */
	public void wasClicked() {
		solid = !solid;
		paintSolid(solid);
	}

	/**
	 * Ordnet der Zelle die Nummer der Insel zu, zu der sie gehört, und zeigt
	 * dieNummer als Text des Buttons.
	 *
	 * @param island Nummer der zugeordneten Insel
	 */
	public void setIsland(int island) {
		this.island = island;
		setText("" + island);
	}

	/**
	 * Setzt die Zuordnung der Zelle und die Darstellung auf den initialen Zustand
	 * zurück.
	 */
	public void reset() {	
		solid = false;
		setEnabled(true);
		paintSolid(false);
		setText(null);
	}

	/**
	 * Passt die Hintergrundfarbe der Schaltfläche an den übergebenen
	 * Terrain-Zustand an.
	 * 
	 * Der logische Zustand der Zelle wird durch diese Methode nicht verändert.
	 *
	 * @param solid true für Land, false für Wasser
	 */
	private void paintSolid(boolean solid) {
		setBackground(solid ? COLOR_LAND : COLOR_WATER);
	}
}