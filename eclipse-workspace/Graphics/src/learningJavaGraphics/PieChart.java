package learningJavaGraphics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.StringTokenizer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PieChart extends JPanel implements ActionListener {
	protected double[] amounts;
	protected String[] labels;
	
	protected ChartPanel chart;
	
	protected InputPanel input;
	
	PieChart(double[] amounts, String[] labels){
		
		setLayout(new BorderLayout());
		this.amounts = amounts;
		this.labels = labels;
		
		this.chart = new ChartPanel(this);
		this.input = new InputPanel(this);
		
		add(chart, BorderLayout.CENTER);
		add(input, BorderLayout.SOUTH);
		
	}

	protected class ChartPanel extends JPanel {
		protected PieChart dataContainer;
		
		protected double[] amounts;
		
		protected double[] percents;
		
		protected double total;
		
		protected Color[] colors = {Color.RED, Color.YELLOW, Color.MAGENTA, Color.GREEN, Color.CYAN, Color.WHITE};
		
		
		ChartPanel(PieChart dataContainer){
			setBackground(Color.BLUE);
			this.dataContainer = dataContainer;
			this.updateData();
		}
		
		public void updateData() {
			amounts = dataContainer.amounts;
			total = 0;
			
			for(double d : amounts) {
				total = total + d;
			}
			
			percents = new double[amounts.length];
			
			for(int i = 0; i < percents.length; i ++) {
				percents[i] = amounts[i]/total;
			}
		}
		
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			int midX = (int)getWidth()/2;
			int midY = (int)getHeight()/2;
			int offset = (int)(Math.min(midX, midY)/5);
			int radius = (int)(Math.min(midX, midY)/2);

			int startAngle = 0;
			
			for(int i = 0; i < dataContainer.labels.length; i++) {
				g.setColor(colors[i]);
				
				//draw arc
				int arcLength = (int)((amounts[i]/total)*360);
				g.fillArc(midX - 2*radius, midY - radius, 2*radius, 2*radius, startAngle, arcLength);
				startAngle = startAngle + arcLength;
				
				g.drawString(dataContainer.labels[i] + "    $" + Double.toString(amounts[i]) + "    " + Double.toString(percents[i]*100)+"%" , midX + offset , midY - radius + (i)*offset);
				
				//this creates a rectangle proportional to the data's percentage.  4*offset is the maximum size of the bar in the bar chart.
				g.fillRect(midX + offset, midY - radius + (i)*offset + 3, (int)(percents[i]*4*offset), (int)(offset/2));

			}
			g.setColor(Color.BLACK);
			g.drawOval(midX - 2*radius, midY - radius, 2*radius, 2*radius);
		}
	}
	
	
	protected class InputPanel extends JPanel {
		public JButton resetButton;
		public JTextField inputField;
		
		InputPanel(PieChart listener){
			setBackground(Color.GRAY);
			setLayout(new BorderLayout());
			resetButton = new JButton("Redraw");
			resetButton.addActionListener(listener);
			add(resetButton, BorderLayout.NORTH);
			add(new JLabel("Enter # of offices, [office, sales amount]"), BorderLayout.WEST);
			inputField = new JTextField(15); 
			add(inputField, BorderLayout.SOUTH);
		}
		@Override
		protected void paintComponent(Graphics g) {
			// TODO Auto-generated method stub
			super.paintComponent(g);
		}
	}
	//5, North, 20, South, 25, East, 15, West, 30, Midwest, 10
	@Override
	public void actionPerformed(ActionEvent e) {
		try {
		StringTokenizer stk = new StringTokenizer(input.inputField.getText(), ",");
		int n = Integer.parseInt(stk.nextToken().trim());
		this.amounts = new double[n];
		this.labels = new String[n];
		
		for(int i = 0; i < n; i++) {
			this.labels[i] = stk.nextToken().trim();
			this.amounts[i] = Double.parseDouble(stk.nextToken().trim());
		}
		//update data and computations
		this.chart.updateData();
		chart.repaint();
		}
		catch(Exception err){
			JOptionPane.showMessageDialog(null, err);
		}
	}

	public static void main(String[] args) {
		//default data
		double[] sales = {20, 30, 40, 10};
		String[] offices = {"North", "South", "East", "West"};
				
		JFrame mainWindow = new JFrame();
		mainWindow.setTitle("Pie Charts can be misleading. Bar Charts are better.");
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		PieChart piePanel = new PieChart(sales, offices);
		mainWindow.setContentPane(piePanel);
		mainWindow.setSize(615,615);
		mainWindow.setVisible(true);
	}

}
