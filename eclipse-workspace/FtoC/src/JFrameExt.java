
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class JFrameExt extends JFrame implements ActionListener {
	private JPanel mainPanel, fromPanel, toPanel, buttonPanel;
	private JTextField fromField, toField;
	private JButton fToC, cToF;
	private JLabel fromLabel, toLabel;
	
	final static int hGap = 1;
	final static int vGap = 10;
	final static int fieldCols = 10;
	
	public JFrameExt() {
		//panel to hold the other panels
		mainPanel = new JPanel();
		
		mainPanel.setLayout(new GridLayout(3,1));
		
		//from panel
		fromPanel = new JPanel();
		
		fromPanel.setLayout(new FlowLayout(FlowLayout.CENTER, hGap, vGap));
		
		fromPanel.add(new JLabel("From:"));
		
		fromField = new JTextField(fieldCols);
		
		fromPanel.add(fromField);
		
		fromLabel = new JLabel("  ");
		
		fromPanel.add(fromLabel);
		
		fromPanel.setBackground(Color.ORANGE);
		
		
		
		//to panel
		toPanel = new JPanel();
		
		toPanel.setLayout(new FlowLayout(FlowLayout.CENTER, hGap, vGap));
		
		toPanel.add(new JLabel("  To:"));
		
		toField = new JTextField(fieldCols);
		
		toField.setEditable(false);
		
		toPanel.add(toField);
		
		toLabel = new JLabel("  ");
		
		toPanel.add(toLabel);
		
		toPanel.setBackground(Color.CYAN);
		
		//fToC panel
		buttonPanel = new JPanel();
		
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, hGap, vGap));
		
		fToC = new JButton("Fahrenheit to Celsius");
		
		fToC.addActionListener(this);
		
		buttonPanel.add(fToC);
		
		cToF = new JButton("Celsius to Fahrenheit");
		
		cToF.addActionListener(this);
		
		buttonPanel.add(cToF);
		
		buttonPanel.setBackground(Color.PINK);
		
		
		//add panels to main panel
		mainPanel.add(fromPanel);
		mainPanel.add(toPanel);
		mainPanel.add(buttonPanel);
	
		//set main pane as frame's contentpane
		this.setContentPane(mainPanel);
		
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
	}
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String from = fromField.getText().trim();
		try {
			double temp = Double.parseDouble(from);
			if(e.getSource().equals(fToC)){
				fromLabel.setText("\u00B0" +"F");
				toLabel.setText("\u00B0" + "C");
				temp = (5.0/9.0)*(temp - 32.0);
				toField.setText(Double.toString(temp));
			}
			
			if(e.getSource().equals(cToF)) {
				toLabel.setText("\u00B0" +"F");
				fromLabel.setText("\u00B0" +"C");
				temp = (9.0/5.0)*temp + 32.0;
				toField.setText(Double.toString(temp));
			}
		}
		catch (NumberFormatException err) {
			JOptionPane.showMessageDialog(null, "Invalid input");
			fromField.setText("");
			toField.setText("");
		}
		

	}

}
