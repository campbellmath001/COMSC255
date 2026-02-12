import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class JFrameExt extends JFrame implements ActionListener {
	//components
	private JButton b1;
	private JButton b2;
	private JTextField text1;
	private JPanel panel1;
	
	private int count;
	
	public JFrameExt() {
		super();
		
		this.count = 0;
		
		this.b1 = new JButton("Click Me");
		b1.addActionListener(this);
		
		this.b2 = new JButton("Click Me too");
		b2.addActionListener(this);
		
		this.text1 = new JTextField(10);
		this.text1.setEditable(false);
		
		panel1 = new JPanel();
		
		panel1.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 10));
		
		panel1.add(b1);
		panel1.add(text1);
		panel1.add(b2);
		
		this.add(panel1);
		
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		
	}
	
	//event handler
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(b1)) {
			count++;
			text1.setText("Hello  " + Integer.toString(count));
		}
		
		if (e.getSource().equals(b2)) {
			count--;
			text1.setText("Hello  " + Integer.toString(count));
		}

	}

}
