import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class testPanel extends JPanel {
	int h, w;
	
	public testPanel() {
		this.h = getHeight();
		this.w = getWidth(); 
	}
	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		this.h = getHeight();
		this.w = getWidth(); 
		g.drawString(Integer.toString(w) +" , " + Integer.toString(h), 50, 50);
		g.drawString("Yo",w/2, h/2);
	}
	public static void main(String[] args) {
		// make a JFRAME and put a testpanel in it 
		JFrame mainWindow = new JFrame();
		mainWindow.setTitle("Guessing Game GUI");
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainWindow.setContentPane(new testPanel());
		mainWindow.setSize(600,300);
		mainWindow.setVisible(true);
	}

}
