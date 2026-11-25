package swing;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import logic.Cell;
import logic.TerrainFunctions;

public class TerrainPanel extends JPanel {

	private static final int DIM = 30;

	List<CellButton> buttons;

	public TerrainPanel() {
		super();
		createButtonTerrain(10, 10, false);
	}

	private void createButtonTerrain(int rows, int cols, boolean repeating) {

		if (repeating) {
			clearTerrain();
			GameFrame.getGame().setSize((rows + 1) * DIM, cols * DIM);
		}

		setLayout(new GridLayout(rows + 1, cols));
		createButtons(cols, cols);

		if (!repeating)
			createAdditionalButtons();
	}

	private void createButtons(int rows, int cols) {
		buttons = new ArrayList<CellButton>(rows * cols);

		CellButton b;

		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				b = new CellButton(i, j);
				add(b);
				buttons.add(b);
			}
		}
	}

	private void createAdditionalButtons() {
		createButtonForCalculate();
		createButtonForReset();
	}

	private void createButtonForCalculate() {

		JButton button = new JButton();
		add(button);
		button.addActionListener(_ -> check());
		button.setIcon(new ImageIcon("calculate.png"));
	}

	private void createButtonForReset() {
		JButton button = new JButton();
		add(button);
		button.addActionListener(_ -> reset());
		button.setIcon(new ImageIcon("reset.png"));
	}

	private void reset() {
//		buttons.stream().forEach(b -> {
//			b.reset();
//		});
		for (CellButton b : buttons)
			b.reset();
	}

	private void check() {

		for (CellButton b : buttons)
			b.setEnabled(false);

		ArrayList<Cell> cells = new ArrayList<Cell>();
		TerrainFunctions.marker.accept(buttons, cells);
		TerrainFunctions.neighborsMaker(cells);

		for (Cell cell : cells) {
			CellButton cb = getButtonAt(cell.i, cell.j);
			if (cb != null)
				cb.setIsland(cell.getMarker());
		}
	}

	private CellButton getButtonAt(int i, int j) {
		for (CellButton cb : buttons) {
			if (cb.i == i && cb.j == j)
				return cb;
		}
		return null;
	}

	private void clearTerrain() {
		if (buttons != null)
			buttons.stream().forEach(b -> {
				remove(b);
			});
	}

}
