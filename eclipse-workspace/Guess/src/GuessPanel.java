import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;

@SuppressWarnings("serial")
public class GuessPanel extends JPanel implements ActionListener {
	//move all the initializations to the constructor!!!
	private JPanel guessPanel = new JPanel();
	private JLabel guessLabel1 = new JLabel("Guess a number between 1 and 7: ");
	private JTextField guessField = new JTextField(2);
	private JLabel guessLabel2 = new JLabel("Press enter to guess.");
	
	private JPanel textPanel = new JPanel();
	private JScrollPane scrollPane;
	private JTextArea textArea = new JTextArea(10,40);
	
	private JPanel bottomPanel = new JPanel();
	private JPanel statsPanel = new JPanel();
	private JPanel resetPanel = new JPanel();
	
	private JLabel gamesPlayedLabel = new JLabel();
	private JLabel guessesMadeLabel = new JLabel();
	private JLabel avgGuessesLabel = new JLabel();
	private JButton resetButton = new JButton("Reset");
	
	private Guess guess;
	
	private int gamesPlayed;
	
	private int guessesMade;
	
	private double avgGuessPerGame;
	
	public GuessPanel() {
		//start first game
		guess = new Guess();
		gamesPlayed = 1;
		
		//set mainPanelLayout
		this.setLayout(new BorderLayout());
		
		//guessPanel
		guessPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		guessPanel.add(guessLabel1);
		guessPanel.add(guessField);
		guessPanel.add(guessLabel2);
		
		//add listener
		guessField.addActionListener(this);
		
		//add to main
		this.add(guessPanel, BorderLayout.NORTH);
		
		//textpanel
		scrollPane = new JScrollPane(textArea);
		scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		textPanel.add(scrollPane);
		textArea.append("Welcome to Guess Game. Enter a Guess.\n");
		this.add(textPanel, BorderLayout.CENTER);
		
		
		//bottom panel
		bottomPanel.setLayout(new GridLayout(1, 2));
		
		statsPanel.setLayout(new GridLayout(3,1));
		statsPanel.add(guessesMadeLabel);
		statsPanel.add(gamesPlayedLabel);
		statsPanel.add(avgGuessesLabel);
		bottomPanel.add(statsPanel);
		
		resetPanel.add(resetButton);
		resetButton.addActionListener(this);
		
		bottomPanel.add(resetPanel);
		
		this.add(bottomPanel, BorderLayout.SOUTH);
		
		updateStats();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource().equals(resetButton)) {
			textArea.append("Starting New Game. Enter a guess.\n");
			guess = new Guess();
			guessField.setText("");
			gamesPlayed++;
			updateStats();
			textArea.setCaretPosition(textArea.getDocument().getLength());
		}
		if (e.getSource().equals(guessField)) {
			try {
				String userGuess = guessField.getText().trim();
				guess.checkGuess(userGuess);
				gamesPlayed++;
				textArea.append(userGuess + " is correct! Starting New Game. Enter a guess.\n");
				guess = new Guess();			
			}
			catch (Guess.GuessNotWholeNumberException err) {
				textArea.append(err.getMessage() + "\n");
			} 
			catch (Guess.GuessOutofRangeException err) {
				textArea.append(err.getMessage() + "\n");
			} 
			catch (Guess.GuessTooBigException err) {
				textArea.append(err.getMessage() + "\n");
			} 
			catch (Guess.GuessTooSmallException err) {
				textArea.append(err.getMessage() + "\n");
			}
			finally {
				//reset guess field and update stats
				guessField.setText("");
				guessesMade++;
				updateStats();
				textArea.setCaretPosition(textArea.getDocument().getLength());
			}
		}
		
	}
	public void updateStats() {
		gamesPlayedLabel.setText("Games Played: " + gamesPlayed);
		guessesMadeLabel.setText("Guesses made: " + guessesMade);
		avgGuessPerGame = ((double)guessesMade)/gamesPlayed;
		avgGuessesLabel.setText("Average Guesses per Game: " + avgGuessPerGame);
	}
	
	
	public static void main(String[] args) {
		// make a JFRAME and put a guesspanel in it 
		JFrame mainWindow = new JFrame();
		mainWindow.setTitle("Guessing Game GUI");
		mainWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainWindow.setContentPane(new GuessPanel());
		mainWindow.setSize(600,300);
		mainWindow.setVisible(true);
	}
}
