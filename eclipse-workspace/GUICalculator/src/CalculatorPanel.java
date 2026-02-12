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

public class CalculatorPanel extends JPanel implements ActionListener {
	private static final long serialVersionUID = 1L;
	//input 1 panel
	private JPanel inPanel1 = new JPanel();
	private JLabel inLabel1 = new JLabel("Number 1: ");
	private JTextField inField1 = new JTextField(10);
	
	//input 2 panel
	private JPanel inPanel2 = new JPanel();
	private JLabel inLabel2 = new JLabel("Number 2: ");
	private JTextField inField2 = new JTextField(10);

	//results panel
	private JPanel resultPanel = new JPanel();
	private JLabel resultLabel = new JLabel("Result: ");
	private JTextField resultField = new JTextField(10);
	
	//button panel
	private JPanel buttonPanel = new JPanel();
	private JButton addButton = new JButton("Add");
	private JButton subButton = new JButton("Subtract");
	private JButton multButton = new JButton("Multiply");
	private JButton divButton = new JButton("Divide");
	private JButton clearButton = new JButton("Clear");
	
	public CalculatorPanel() {
		this.setLayout(new GridLayout(4,1));
		
		//inpanel1
		inPanel1.setLayout(new FlowLayout(FlowLayout.CENTER));
		inPanel1.add(inLabel1);
		inPanel1.add(inField1);
		inPanel1.setBackground(Color.RED);
		this.add(inPanel1);
		
		//inpanel1
		inPanel2.setLayout(new FlowLayout(FlowLayout.CENTER));
		inPanel2.add(inLabel2);
		inPanel2.add(inField2);
		inPanel2.setBackground(Color.WHITE);
		this.add(inPanel2);
		
		//resultpanel
		resultPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		resultPanel.add(resultLabel);
		resultPanel.add(resultField);
		resultField.setEditable(false);
		resultPanel.setBackground(Color.RED);
		this.add(resultPanel);
		
		//buttonpanel
		addButton.addActionListener(this);
		buttonPanel.add(addButton);
		
		subButton.addActionListener(this);
		buttonPanel.add(subButton);
		
		multButton.addActionListener(this);
		buttonPanel.add(multButton);
		
		divButton.addActionListener(this);
		buttonPanel.add(divButton);
		
		clearButton.addActionListener(this);
		buttonPanel.add(clearButton);
		
		this.add(buttonPanel);
		
	}
	
	public void clearFields() {
		inField1.setText("");
		inField2.setText("");
		resultField.setText("");
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(clearButton)) {
			clearFields();
			//don't try to parse fields
			return;
		}
		
		try {
			double in1 = Double.parseDouble(inField1.getText().trim());
			double in2 = Double.parseDouble(inField2.getText().trim());
			
			if (e.getSource().equals(addButton)) {
				resultField.setText(Double.toString(in1 + in2));
			}
			else if (e.getSource().equals(subButton)) {
				resultField.setText(Double.toString(in1 - in2));
			}
			else if (e.getSource().equals(multButton)) {
				resultField.setText(Double.toString(in1*in2));
			}
			else if (e.getSource().equals(divButton)) {
				if (in2 == 0) {
					throw new Exception("Division by zero is undefined");
				}
				resultField.setText(Double.toString(in1 / in2));
			}
		}
		catch (Exception err) {
			JOptionPane.showMessageDialog(null, "Invalid Input \n" + err.getMessage());
			clearFields();
		}
	}

	public static void main(String[] args) {
		// create a JFRAME and put a calculator panel in it
		JFrame mainWindow = new JFrame();
		mainWindow.setTitle("GUI Calculator");
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainWindow.setContentPane(new CalculatorPanel());
		mainWindow.setSize(600,300);
		mainWindow.setVisible(true);
	}

}
