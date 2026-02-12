import javax.swing.JOptionPane;

public interface Status {
	//default implementation
	public default void displayStatus() {
		JOptionPane.showMessageDialog(null, this.getStatus());
	}
	
	public String getStatus();
	
}
