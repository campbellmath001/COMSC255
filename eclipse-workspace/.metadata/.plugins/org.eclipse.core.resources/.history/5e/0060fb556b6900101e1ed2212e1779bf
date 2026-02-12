package learningJavaGraphics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

@SuppressWarnings("serial")
public class DrawPanel extends JPanel implements ActionListener {
	picturePanel pPanel;
	buttonPanel bPanel;
	
	public DrawPanel(){
		setLayout(new BorderLayout());
		
		pPanel = new picturePanel(this);
		this.add(pPanel, BorderLayout.CENTER);
		
		bPanel = new buttonPanel(this);
		this.add(bPanel, BorderLayout.SOUTH);
	}
	protected class picturePanel extends JPanel {
		private String pictureType = "Happy";
		private String[] pictures = {"/home/michael/eclipse-workspace/Graphics/test0.jpeg", 
				"/home/michael/eclipse-workspace/Graphics/test1.jpeg",
				"/home/michael/eclipse-workspace/Graphics/test2.jpg",
				"/home/michael/eclipse-workspace/Graphics/test3.jpeg",
				"/home/michael/eclipse-workspace/Graphics/test4.jpeg",
				"/home/michael/eclipse-workspace/Graphics/test5.jpeg"};
		private ImageIcon icon;
		private Image image;
		
		picturePanel(DrawPanel listener){
			this.setBackground(Color.WHITE);
		}
		public void setType(String pictureType) {
			this.pictureType = pictureType;
			if (pictureType.equalsIgnoreCase("Picture")) {
				int n = ( (int) (Math.random ( ) * 5 )  );
				this.icon = new ImageIcon(pictures[n]);
				this.image = icon.getImage();
			}

			this.repaint();
			
		}
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			//useful lengths and coordinates
			int midX = (int)getWidth()/2;
			int midY = (int)getHeight()/2;
			int offset = (int)(Math.min(midX, midY)/5);
			int radius = (int)(Math.min(midX, midY)/2);
			
			switch (pictureType) {
			case "Happy":
				g.drawOval(midX - radius, midY - radius, 2*radius, 2*radius);
				g.drawOval(midX - (int)(0.5*radius), midY - (int)(0.5*radius), offset, offset);
				g.drawOval(midX + (int)(0.25*radius), midY - (int)(0.5*radius), offset, offset);
				g.drawArc(midX - offset, midY + offset, 2*offset, offset, 225, 90);
				break;
			case "Sad":
				g.drawOval(midX - radius, midY - radius, 2*radius, 2*radius);
				g.drawOval(midX - (int)(0.5*radius), midY - (int)(0.5*radius), offset, offset);
				g.drawOval(midX + (int)(0.25*radius), midY - (int)(0.5*radius), offset, offset);
				g.drawArc(midX - offset, midY + offset, 2*offset, offset, 45, 90);
				break;
			case "Picture":
				g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
				
			}
		}
		
	}
	
	protected class buttonPanel extends JPanel {
		JButton happy, sad, picture;
		
		buttonPanel(DrawPanel listener){
			happy = new JButton("Happy");
			happy.addActionListener(listener);
			this.add(happy);
			sad = new JButton("Sad");
			sad.addActionListener(listener);
			this.add(sad);
			
			picture = new JButton("Picture");
			picture.addActionListener(listener);
			this.add(picture);
			
			this.setBackground(Color.ORANGE);
		}
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource().equals(bPanel.happy)) {
			pPanel.setType("Happy");
		}
		if (e.getSource().equals(bPanel.sad)) {
			pPanel.setType("Sad");
		}
		if(e.getSource().equals(bPanel.picture)) {
			pPanel.setType("Picture");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JFrame mainWindow = new JFrame();
		mainWindow.setTitle("learning to draw");
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		DrawPanel dPanel = new DrawPanel();
		mainWindow.setContentPane(dPanel);
		mainWindow.setSize(615,615);
		mainWindow.setVisible(true);
	}

}
