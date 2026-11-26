package swing;

import java.awt.Color;

import javax.swing.JButton;

public class CellButton extends JButton{

	public int i;
	public int j;
	public int island = -1;
	public boolean solid = false;

	public CellButton(int row, int col) {
		this();
		i = row;
		j = col;
	}

	public CellButton() {
		super();
		setBackground(Color.WHITE);
		setForeground(Color.WHITE);
		setFocusPainted(false);
		addActionListener(_-> wasClicked());
	}
	
	public void wasClicked() {
		solid = !solid;
		paintSolid(solid);
	}
	
	public void setIsland(int island) {
		this.island = island;
		setText("" + island);	
	}

	public void reset() {
		paintSolid(false);
		solid = false;
		island = -1;
		setEnabled(true);
		setText(null);
	}

	private void paintSolid(boolean solid) {
		setBackground(solid ? Color.BLACK : Color.WHITE);
	}
}
