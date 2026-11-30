package swing;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.UIManager;

public class GameFrame extends JFrame{
	
	private static GameFrame game;
	
	private GameFrame() {
		super("Inseln");
		
		setBounds(2000, 100, 600, 640);
//		setLocation(2000, 100);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		add(new TerrainPanel());
		pack();
		setLocationRelativeTo(null);
		UIManager.put("Button.disabledText", Color.BLACK);
		setVisible(true);
	}
	
	public void resiseTo(int width, int heigth) {
		setSize(width, heigth);
		revalidate();
		repaint();
	}
	
	public static GameFrame getGame() {
		return game;
	}
	
	public static void main(String[] args) {
		game = new GameFrame();
	}
}
